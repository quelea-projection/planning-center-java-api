/**
 * Retrofit interfaces for Planning Center Services resources and operations.
 *
 * <p>Navigate from a client through the desired resource path, then call its
 * {@code api()} method. The selected path determines the URL relative to which
 * the interface's HTTP routes are resolved. An interface can therefore be
 * reused in different documented parent scopes.</p>
 *
 * <p>Each method returns a Retrofit {@link retrofit2.Call}. Calling the method
 * only constructs a request; use {@link retrofit2.Call#execute()} to run it
 * synchronously or {@link retrofit2.Call#enqueue(retrofit2.Callback)} to run it
 * asynchronously. Check {@link retrofit2.Response#isSuccessful()} before using
 * the response body: an HTTP error is represented by a response, while a network
 * failure can throw an {@link java.io.IOException} or reach the failure callback.
 * A call can be executed once; use {@link retrofit2.Call#clone()} to repeat it.</p>
 *
 * <p>JSON:API responses contain data and may also contain metadata, links and
 * included resources. A collection response represents one page, not an
 * automatically fetched complete collection. Query-map overloads accept the
 * documented filter, include, sorting, field and pagination parameters supported
 * by the particular endpoint. For example, to request the first page of up to
 * 50 items while retaining this library's default includes:</p>
 * <pre>{@code
 * Map<String, String> query = new HashMap<>();
 * query.put("per_page", "50");
 * Call<JSONAPIDocument<List<Item>>> call = client.services()
 *         .serviceType(serviceTypeId).plan(planId).items().api().get(query);
 * }</pre>
 * <p>Pass an {@code include} entry to replace the default include list, or use
 * the collection's {@code getWithParams} method, where available, to avoid
 * adding default includes. The supported query keys vary by endpoint.
 * {@link org.quelea.planningcenter.util.Pagination#getAll(java.util.Map, java.util.function.Function)}
 * can fetch all pages synchronously; it keeps the results in memory. Raw
 * {@link okhttp3.ResponseBody} values are for
 * contracts where the response is intentionally not modelled; close them after use.
 * Write methods accepting a {@link okhttp3.RequestBody} require the caller to
 * supply the shape and media type expected by that operation. The write helper
 * classes in this package construct documents for common operations.</p>
 *
 * <p>The server enforces scopes and permissions. See the
 * <a href="https://api.planningcenteronline.com/docs/apps/services">Services API reference</a>
 * for endpoint-specific fields, allowed parameters and access requirements.</p>
 */
package org.quelea.planningcenter.service.services;
