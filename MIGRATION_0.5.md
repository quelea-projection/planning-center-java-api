# Migrating from 0.4.1 to 0.5.0

Version 0.5.0 is a breaking release that replaces Retrofit, OkHttp and the
JSON:API converter with a JDK HTTP client and library-owned request, response
and JSON:API types. Java 21 remains the minimum. Recompile your application and
any libraries that use the Planning Center client after updating; 0.4.1
bytecode that references the old types is not binary compatible.

These notes describe the 0.5.0 API. Check that the version has been published
before switching a Maven or Gradle dependency to it.

## Replace HTTP and document types

Most resource navigation is still organised around
`client.services().<resource>().api()`, but the returned calls and bodies use
types from this library. Change imports and method signatures as follows:

| 0.4.1 type | 0.5.0 type |
| --- | --- |
| `retrofit2.Call<T>` | `org.quelea.planningcenter.http.ApiCall<T>` |
| `retrofit2.Response<T>` | `org.quelea.planningcenter.http.ApiResponse<T>` |
| `retrofit2.Callback<T>` | `org.quelea.planningcenter.http.ApiCallback<T>` |
| `okhttp3.RequestBody` | `org.quelea.planningcenter.http.ApiRequestBody` |
| `okhttp3.MediaType` | `org.quelea.planningcenter.http.ApiMediaType` |
| `okhttp3.ResponseBody` | `org.quelea.planningcenter.http.ApiResponseBody` |
| `com.github.jasminb.jsonapi.JSONAPIDocument<T>` | `org.quelea.planningcenter.jsonapi.JSONAPIDocument<T>` |
| `com.github.jasminb.jsonapi.Link` and `Links` | `org.quelea.planningcenter.jsonapi.Link` and `Links` |
| `com.github.jasminb.jsonapi.annotations` | `org.quelea.planningcenter.jsonapi.annotations` |

These are different classes, not aliases: update parameters, return types,
imports and any adapters you wrote for Retrofit or OkHttp. The raw
`PlanningCenterClient.request(...)` and `uploadFile(...)` methods now return
`ApiCall<ApiResponseBody>`. Direct construction of path objects also changes:
their constructors take the library's `ApiClient` rather than Retrofit.
Resource IDs passed to navigation methods are now encoded as individual URL
path segments. Pass unencoded IDs; empty IDs and `.` or `..` are rejected.

## Execute a typed request

For example, retrieving one page of songs with a personal access token:

```java
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import org.quelea.planningcenter.PlanningCenterClient;
import org.quelea.planningcenter.http.ApiResponse;
import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Song;

public class ListSongs {
    public static void main(String[] args) throws IOException {
        String clientId = Objects.requireNonNull(System.getenv("PCO_CLIENT_ID"));
        String secret = Objects.requireNonNull(System.getenv("PCO_CLIENT_SECRET"));
        PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken(clientId, secret);

        try (ApiResponse<JSONAPIDocument<List<Song>>> response =
                client.services().songs().api().get().execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Song request failed with HTTP " + response.code());
            }
            JSONAPIDocument<List<Song>> document = response.body();
            if (document == null || document.get() == null) {
                throw new IOException("Song response has no data");
            }
            for (Song song : document.get()) {
                System.out.println(song.getTitle());
            }
        }
    }
}
```

An HTTP error produces an `ApiResponse` with an unsuccessful status and a raw
`errorBody()`; network, cancellation and decoding failures are reported as
`IOException`. A successful no-content response can have a null body. The
call returned by an operation is single-use: use `clone()` to create another
call. `enqueue(ApiCallback<T>)` is available for asynchronous execution;
its callback should not assume it runs on a user-interface thread. A call can
also be canceled with `cancel()`.

`Pagination.getAll(parameters, client.services().songs().api()::get)` remains
available for synchronous collection traversal. It follows validated next-page
links and keeps the supplied filters. Ordinary collection calls still return
one page.

## Request bodies, raw responses and uploads

Existing write helpers such as `SongWrite.document(...)` and
`PlanWrite.document(...)` now return `ApiRequestBody`. For a custom JSON body,
construct one explicitly:

```java
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;

ApiRequestBody body = ApiRequestBody.create(
        jsonText, ApiMediaType.get("application/vnd.api+json"));
```

The `String` overload encodes text as UTF-8; a byte-array overload is also
available. Use `ApiRequestBody.fromFile(path, mediaType)` to stream a file
without loading it all into memory. Raw requests and upload responses use `ApiResponseBody.string()`,
`bytes()` or `byteStream()` to read the body. Close the `ApiResponse` when
finished, including for errors. Responses are buffered in memory in 0.5.0;
account for this when requesting large responses.

## JSON:API documents

`JSONAPIDocument.get()` still returns the primary resource or resource list,
and `getLinks().getNext()` is available when a next link is present. The new
document and link classes are independent of the old converter. For example,
`getMeta()` now returns Jackson `JsonNode` rather than a map. Top-level errors,
JSON:API version information and the original document are available through
`getErrors()`, `getJsonapi()` and `getRaw()`. Code that constructs or mutates
the old converter's document, link or error classes needs to be rewritten for
the new types. Named links can be read using `Links.get(name)` or
`Links.asMap()`; the old mutable link and document methods are not available.

## Authentication and verification

The entry points for personal access tokens and OAuth remain
`PlanningCenterClient.withPersonalAccessToken(...)` and
`new PlanningCenterClient(AuthToken)`. Persist rotated OAuth refresh tokens
securely with `RefreshTokenUpdater`. The default OAuth token clients no longer
automatically follow redirects, so credentials in token request bodies are not
forwarded to a redirect target. API calls retain credentials for same-origin
redirects. Cross-origin GET and HEAD redirects are followed without credentials;
redirects that would forward a body across origins and HTTPS-to-HTTP downgrades
are rejected.

API HTTP exchanges have a default timeout of 30 seconds, including reading the
response body. To use a different positive duration, pass it as the final
argument to `new PlanningCenterClient(authToken, timeout)` or
`PlanningCenterClient.withPersonalAccessToken(clientId, secret, timeout)`.
The timeout applies to each HTTP exchange, not to retry delays or OAuth token
exchanges, which have their own timeout.

The migration is tested with local fixtures. It has not been verified end to
end against a live Planning Center account; the documented Services contract
uncertainties in [the inventory](SERVICES_ENDPOINT_INVENTORY.md) still apply.
