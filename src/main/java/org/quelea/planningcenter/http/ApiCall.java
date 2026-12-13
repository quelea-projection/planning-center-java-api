package org.quelea.planningcenter.http;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.io.ByteArrayInputStream;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;
import java.util.zip.GZIPInputStream;
import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.jsonapi.ResourceConverter;

/**
 * A single-use HTTP call. Clone a call to execute it again.
 * @param <T> decoded successful response type
 */
public final class ApiCall<T> implements Cloneable {
    private final HttpClient client;
    private final ApiRequest request;
    private final Type responseType;
    private final ResourceConverter converter;
    private final Supplier<String> authorization;
    private final Duration timeout;
    private final AtomicBoolean executed = new AtomicBoolean();
    private volatile boolean canceled;
    private volatile CompletableFuture<HttpResponse<byte[]>> inFlight;

    ApiCall(HttpClient client, ApiRequest request, Type responseType, ResourceConverter converter,
            Supplier<String> authorization, Duration timeout) {
        this.client=client; this.request=request; this.responseType=responseType; this.converter=converter;
        this.authorization=authorization; this.timeout=timeout;
    }

    /**
     * Executes this call synchronously.
     * The configured timeout applies separately to each HTTP exchange, including
     * receipt of its full response body, when redirects are followed.
     * @return HTTP response; check its status before using the body
     * @throws IOException on transport, cancellation or decoding failure
     * @throws IllegalStateException if this call was already executed
     */
    public ApiResponse<T> execute() throws IOException {
        markExecuted();
        return executeOnce();
    }

    /**
     * Executes this call asynchronously and invokes the callback once.
     * @param callback response or failure recipient
     * @throws IllegalStateException if this call was already executed
     */
    public void enqueue(ApiCallback<T> callback) {
        Objects.requireNonNull(callback, "callback");
        markExecuted();
        CompletableFuture.runAsync(() -> {
            ApiResponse<T> response;
            try { response=executeOnce(); }
            catch (Throwable ex) { callback.onFailure(this, ex); return; }
            callback.onResponse(this, response);
        });
    }

    private void markExecuted() {
        if (!executed.compareAndSet(false, true)) throw new IllegalStateException("Call already executed");
    }

    /** Requests cancellation, including cancellation of an active HTTP exchange. */
    public void cancel() {
        canceled=true;
        CompletableFuture<?> pending=inFlight;
        if (pending != null) pending.cancel(true);
    }

    /** Returns whether cancellation has been requested.
     * @return whether cancellation has been requested */
    public boolean isCanceled() { return canceled; }
    /** Returns whether this call has been executed or enqueued.
     * @return whether this call has been executed or enqueued */
    public boolean isExecuted() { return executed.get(); }
    /** Returns request method, URL and body.
     * @return request method, URL and body */
    public ApiRequest request() { return request; }
    /** Returns a fresh, unexecuted call with the same request.
     * @return a fresh, unexecuted call with the same request */
    @Override public ApiCall<T> clone() { return new ApiCall<>(client,request,responseType,converter,authorization,timeout); }

    private ApiResponse<T> executeOnce() throws IOException {
        if (canceled) throw new IOException("Call canceled");
        ApiRequest current=request;
        boolean sendCredentials = true;
        for (int redirects=0; ; redirects++) {
            HttpRequest.Builder builder=HttpRequest.newBuilder(current.url().uri()).timeout(timeout);
            if (sendCredentials && authorization != null) builder.header("Authorization", authorization.get());
            builder.header("Accept-Encoding", "gzip");
            ApiRequestBody body=current.body();
            if (body != null && body.contentType() != null) builder.header("Content-Type", body.contentType().toString());
            builder.method(current.method(), body == null ? HttpRequest.BodyPublishers.noBody()
                    : body.publisher());
            HttpResponse<byte[]> raw;
            try {
                inFlight=client.sendAsync(builder.build(), HttpResponse.BodyHandlers.ofByteArray());
                if (canceled) inFlight.cancel(true);
                // HttpRequest's timeout may finish once headers arrive; wait for the
                // entire buffered body with the same per-exchange time limit.
                raw=inFlight.get(timeoutNanos(timeout), TimeUnit.NANOSECONDS);
            } catch (TimeoutException ex) {
                if (inFlight != null) inFlight.cancel(true);
                HttpTimeoutException failure = new HttpTimeoutException("HTTP request timed out after " + timeout);
                failure.initCause(ex);
                throw failure;
            } catch (InterruptedException ex) {
                if (inFlight != null) inFlight.cancel(true);
                Thread.currentThread().interrupt();
                throw new IOException("Call interrupted",ex);
            } catch (CancellationException ex) {
                throw new IOException("Call canceled",ex);
            } catch (ExecutionException ex) {
                Throwable cause=ex.getCause();
                if (cause instanceof IOException) throw (IOException)cause;
                throw new IOException("HTTP request failed",cause);
            }
            int status=raw.statusCode();
            String location=raw.headers().firstValue("Location").orElse(null);
            if (location != null && (status==301 || status==302 || status==303 || status==307 || status==308)) {
                if (redirects >= 10) throw new IOException("Too many redirects");
                ApiUrl next=current.url().resolve(location);
                if (next == null || !next.username().isEmpty() || !next.password().isEmpty()) throw new IOException("Invalid redirect URL");
                String method=current.method(); ApiRequestBody nextBody=current.body();
                if (status == 303) {
                    if (!method.equals("HEAD")) method="GET";
                    nextBody=null;
                } else if ((status==301 || status==302) && !method.equals("GET") && !method.equals("HEAD")) {
                    method="GET"; nextBody=null;
                }
                if (!sameOrigin(current.url(),next)) {
                    if ("https".equals(current.url().scheme()) && !"https".equals(next.scheme()))
                        throw new IOException("HTTPS redirects cannot downgrade to HTTP");
                    if ((!method.equals("GET") && !method.equals("HEAD")) || nextBody != null)
                        throw new IOException("Cross-origin redirects cannot forward request bodies");
                    sendCredentials = false;
                }
                current=new ApiRequest(method,next,nextBody);
                continue;
            }
            ApiHeaders headers=new ApiHeaders(raw.headers().map());
            ApiRawResponse response=new ApiRawResponse(current,status);
            byte[] responseBody = raw.body();
            if (responseBody.length > 0 && "gzip".equalsIgnoreCase(headers.get("Content-Encoding"))) {
                try (GZIPInputStream gzip = new GZIPInputStream(new ByteArrayInputStream(responseBody))) {
                    responseBody = gzip.readAllBytes();
                }
                headers = headers.without("Content-Encoding", "Content-Length");
            }
            if (status < 200 || status >= 300) return new ApiResponse<>(null,new ApiResponseBody(responseBody,headers.get("Content-Type")),headers,response);
            T decoded = decode(responseBody,status,headers.get("Content-Type"));
            return new ApiResponse<>(decoded,null,headers,response);
        }
    }

    private static long timeoutNanos(Duration timeout) {
        try { return timeout.toNanos(); }
        catch (ArithmeticException ex) { return Long.MAX_VALUE; }
    }

    private static boolean sameOrigin(ApiUrl first, ApiUrl second) {
        return first.scheme().equals(second.scheme()) && first.host().equals(second.host()) && first.port()==second.port();
    }

    @SuppressWarnings("unchecked")
    private T decode(byte[] bytes, int status, String contentType) throws IOException {
        if (responseType == Void.class || status==204 || status==205) return null;
        if (responseType == ApiResponseBody.class) return (T)new ApiResponseBody(bytes,contentType);
        if (responseType instanceof ParameterizedType && ((ParameterizedType)responseType).getRawType()==JSONAPIDocument.class) {
            if (converter == null) throw new IOException("No JSON:API converter configured");
            Type type=((ParameterizedType)responseType).getActualTypeArguments()[0];
            try { return (T)converter.readDocument(bytes,type); }
            catch (UncheckedIOException ex) { throw ex.getCause(); }
            catch (RuntimeException ex) { throw new IOException("Invalid JSON:API response",ex); }
        }
        throw new IOException("Unsupported response type: " + responseType);
    }
}
