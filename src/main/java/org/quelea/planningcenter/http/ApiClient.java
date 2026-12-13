package org.quelea.planningcenter.http;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.annotation.DELETE;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.PATCH;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.Path;
import org.quelea.planningcenter.http.annotation.Query;
import org.quelea.planningcenter.http.annotation.QueryMap;
import org.quelea.planningcenter.jsonapi.ResourceConverter;

/** Builds typed API services on Java's HTTP client. */
public final class ApiClient {
    private final ApiUrl baseUrl;
    private final HttpClient client;
    private final ResourceConverter converter;
    private final Supplier<String> authorization;
    private final Duration timeout;

    private ApiClient(Builder builder) {
        baseUrl=Objects.requireNonNull(builder.baseUrl,"baseUrl");
        if (!baseUrl.uri().getRawPath().endsWith("/")) throw new IllegalArgumentException("Base URL must end with /");
        if (!baseUrl.username().isEmpty() || !baseUrl.password().isEmpty()) throw new IllegalArgumentException("Base URL cannot contain credentials");
        client=builder.client == null ? HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NEVER).build() : builder.client;
        if (client.followRedirects()!=HttpClient.Redirect.NEVER) throw new IllegalArgumentException("HTTP client must not follow redirects automatically");
        converter=builder.converter; authorization=builder.authorization; timeout=builder.timeout;
    }

    /** Returns configured base URL.
     * @return configured base URL */
    public ApiUrl baseUrl() { return baseUrl; }

    /** Returns builder retaining this client's transport and configuration.
     * @return builder retaining this client's transport and configuration */
    public Builder newBuilder() {
        return new Builder().baseUrl(baseUrl).client(client).converter(converter).authorization(authorization).timeout(timeout);
    }

    /**
     * Creates a typed service whose annotated methods build HTTP calls.
     * @param <T> service interface type
     * @param service annotated interface
     * @return proxy implementing the interface
     */
    public <T> T create(Class<T> service) {
        Objects.requireNonNull(service,"service");
        if (!service.isInterface()) throw new IllegalArgumentException("Service must be an interface");
        Object proxy=Proxy.newProxyInstance(service.getClassLoader(),new Class<?>[]{service},(instance,method,args) -> {
            if (method.getDeclaringClass()==Object.class) {
                if (method.getName().equals("toString")) return "ApiService("+service.getName()+")";
                if (method.getName().equals("hashCode")) return System.identityHashCode(instance);
                if (method.getName().equals("equals")) return instance==args[0];
            }
            if (method.isDefault()) return InvocationHandler.invokeDefault(instance,method,args==null ? new Object[0] : args);
            return serviceCall(method,args==null ? new Object[0] : args);
        });
        return service.cast(proxy);
    }

    /**
     * Creates a raw HTTP call with a buffered response body.
     * @param method HTTP method
     * @param target target URL
     * @param body optional body
     * @return unexecuted call
     */
    public ApiCall<ApiResponseBody> rawCall(String method, ApiUrl target, ApiRequestBody body) {
        return new ApiCall<>(client,new ApiRequest(method,target,body),ApiResponseBody.class,converter,authorization,timeout);
    }

    private ApiCall<?> serviceCall(Method method, Object[] args) {
        String verb; String path;
        if (method.isAnnotationPresent(GET.class)) { verb="GET"; path=method.getAnnotation(GET.class).value(); }
        else if (method.isAnnotationPresent(POST.class)) { verb="POST"; path=method.getAnnotation(POST.class).value(); }
        else if (method.isAnnotationPresent(PATCH.class)) { verb="PATCH"; path=method.getAnnotation(PATCH.class).value(); }
        else if (method.isAnnotationPresent(DELETE.class)) { verb="DELETE"; path=method.getAnnotation(DELETE.class).value(); }
        else throw new IllegalArgumentException("No HTTP method annotation: "+method);
        ApiRequestBody body=null;
        List<String> query=new ArrayList<>();
        Annotation[][] parameterAnnotations=method.getParameterAnnotations();
        for (int i=0; i<args.length; i++) {
            for (Annotation annotation:parameterAnnotations[i]) {
                if (annotation instanceof Path) {
                    String value=String.valueOf(Objects.requireNonNull(args[i],"path argument"));
                    if (value.equals(".") || value.equals("..")) throw new IllegalArgumentException("Invalid path segment");
                    path=path.replace("{"+((Path)annotation).value()+"}",encode(value));
                } else if (annotation instanceof Query) {
                    if (args[i] instanceof Iterable<?>) {
                        for (Object value:(Iterable<?>)args[i]) if (value!=null) query.add(encode(((Query)annotation).value())+"="+encode(value.toString()));
                    } else if (args[i]!=null) query.add(encode(((Query)annotation).value())+"="+encode(args[i].toString()));
                } else if (annotation instanceof QueryMap) {
                    Map<?,?> parameters=(Map<?,?>)Objects.requireNonNull(args[i],"query parameters");
                    for (Map.Entry<?,?> entry:parameters.entrySet()) query.add(encode(Objects.requireNonNull(entry.getKey(),"query name").toString())+"="+encode(Objects.requireNonNull(entry.getValue(),"query value").toString()));
                } else if (annotation instanceof Body) body=(ApiRequestBody)Objects.requireNonNull(args[i],"body");
            }
        }
        if (!query.isEmpty()) path+=(path.contains("?") ? "&" : "?")+String.join("&",query);
        ApiUrl target=baseUrl.resolve(path);
        if (target==null || !baseUrl.scheme().equals(target.scheme()) || !baseUrl.host().equals(target.host()) || baseUrl.port()!=target.port())
            throw new IllegalArgumentException("Service request must use the configured origin");
        Type result=method.getGenericReturnType();
        if (!(result instanceof ParameterizedType) || ((ParameterizedType)result).getRawType()!=ApiCall.class)
            throw new IllegalArgumentException("Service method must return ApiCall<T>: "+method);
        Type resultType=((ParameterizedType)result).getActualTypeArguments()[0];
        return new ApiCall<>(client,new ApiRequest(verb,target,body),resultType,converter,authorization,timeout);
    }

    private static String encode(String value) {
        return URLEncoder.encode(value,StandardCharsets.UTF_8).replace("+","%20");
    }

    /** Configures an API client. */
    public static final class Builder {
        private ApiUrl baseUrl;
        private HttpClient client;
        private ResourceConverter converter;
        private Supplier<String> authorization;
        private Duration timeout=Duration.ofSeconds(30);

        /** Creates a client builder. */
        public Builder() { }

        /**
         * Sets the base URL, which must end with a slash.
         * @param value absolute base URL
         * @return this builder
         */
        public Builder baseUrl(String value) { return baseUrl(ApiUrl.get(value)); }

        /**
         * Sets the base URL, which must end with a slash.
         * @param value absolute base URL
         * @return this builder
         */
        public Builder baseUrl(ApiUrl value) { baseUrl=value; return this; }

        /**
         * Sets the HTTP client. Redirects must be disabled; this library handles them safely.
         * @param value JDK HTTP client
         * @return this builder
         */
        public Builder client(HttpClient value) { client=value; return this; }

        /**
         * Sets the JSON:API resource converter.
         * @param value converter, or null for raw requests only
         * @return this builder
         */
        public Builder converter(ResourceConverter value) { converter=value; return this; }

        /**
         * Sets a supplier evaluated for each authenticated request.
         * @param value authorization header supplier, or null for no credentials
         * @return this builder
         */
        public Builder authorization(Supplier<String> value) { authorization=value; return this; }

        /**
         * Sets the timeout for each HTTP exchange.
         * @param value positive timeout
         * @return this builder
         */
        public Builder timeout(Duration value) {
            Objects.requireNonNull(value,"timeout");
            if (value.isNegative() || value.isZero()) throw new IllegalArgumentException("Timeout must be positive");
            timeout=value; return this;
        }

        /** Returns configured client.
     * @return configured client */
        public ApiClient build() { return new ApiClient(this); }
    }
}
