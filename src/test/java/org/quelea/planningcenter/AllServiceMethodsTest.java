package org.quelea.planningcenter;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.ApiClient;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;

import static org.junit.jupiter.api.Assertions.*;

/** Checks that every published service method can be turned into an HTTP request. */
class AllServiceMethodsTest {
    @Test void allServiceOperationsConstructRequests() throws Exception {
        ApiClient client = new ApiClient.Builder().baseUrl("https://example.test/services/v2/").build();
        int count = 0;
        for (String group : List.of("services", "current", "webhooks")) {
            String packageName = "org.quelea.planningcenter.service." + group;
            URL resource = getClass().getClassLoader().getResource(packageName.replace('.', '/'));
            assertNotNull(resource, "Missing compiled service package " + packageName);
            try (Stream<Path> files = Files.list(Path.of(resource.toURI()))) {
                for (Path file : files.filter(p -> p.getFileName().toString().endsWith(".class")).toList()) {
                    String fileName = file.getFileName().toString();
                    if (fileName.contains("$") || fileName.equals("package-info.class")) continue;
                    Class<?> service = Class.forName(packageName + "." + fileName.substring(0, fileName.length() - 6));
                    if (!service.isInterface() || !Modifier.isPublic(service.getModifiers())) continue;
                    Object proxy = client.create(service);
                    for (Method method : service.getDeclaredMethods()) {
                        if (!ApiCall.class.equals(method.getReturnType())) continue;
                        List<Object> arguments = new ArrayList<>();
                        for (Class<?> parameter : method.getParameterTypes()) {
                            if (parameter == String.class) arguments.add("example-id");
                            else if (parameter == Map.class) arguments.add(Map.of());
                            else if (parameter == List.class) arguments.add(List.of("example-id"));
                            else if (parameter == ApiRequestBody.class) arguments.add(ApiRequestBody.create("{}", ApiMediaType.get("application/json")));
                            else fail("Unexpected parameter type in " + method + ": " + parameter);
                        }
                        ApiCall<?> call = (ApiCall<?>) assertDoesNotThrow(
                                () -> method.invoke(proxy, arguments.toArray()), method.toString());
                        assertEquals("example.test", call.request().url().host(), method.toString());
                        assertFalse(call.request().url().toString().contains("{"), method.toString());
                        count++;
                    }
                }
            }
        }
        assertTrue(count >= 350, "Expected to exercise the documented service operations; saw " + count);
    }
}
