/**
 * Navigation through the Planning Center Services API.
 *
 * <p>Start with {@link org.quelea.planningcenter.PlanningCenterClient#services()},
 * then follow the methods for the resource and scope you need. A path object
 * describes a URL; it does not make an HTTP request. Its {@code api()} method
 * returns a Retrofit service whose methods create calls. Execute a call
 * synchronously or enqueue it to send the request.
 *
 * <p>The following method reads one page of a plan's items. It checks both the
 * HTTP status and the JSON:API document before using its data:</p>
 * <pre>{@code
 * import java.io.IOException;
 * import java.util.List;
 * import com.github.jasminb.jsonapi.JSONAPIDocument;
 * import org.quelea.planningcenter.PlanningCenterClient;
 * import org.quelea.planningcenter.model.services.Item;
 * import retrofit2.Response;
 *
 * static List<Item> firstPage(PlanningCenterClient client,
 *                             String serviceTypeId, String planId) throws IOException {
 *     Response<JSONAPIDocument<List<Item>>> response = client.services()
 *             .serviceType(serviceTypeId).plan(planId).items().api().get().execute();
 *     if (!response.isSuccessful()) {
 *         if (response.errorBody() != null) response.errorBody().close();
 *         throw new IOException("Planning Center returned HTTP " + response.code());
 *     }
 *     JSONAPIDocument<List<Item>> document = response.body();
 *     if (document == null || document.get() == null) {
 *         throw new IOException("The response has no item data");
 *     }
 *     return document.get();
 * }
 * }</pre>
 *
 * <p>Collection reads return a single page. To request every page, pass the
 * service's query-map overload to the synchronous
 * {@link org.quelea.planningcenter.util.Pagination#getAll(java.util.Map, java.util.function.Function)}
 * helper, for example:</p>
 * <pre>{@code
 * // With client, serviceTypeId, and planId as above:
 * ItemsService itemsService = client.services()
 *         .serviceType(serviceTypeId).plan(planId).items().api();
 * List<Item> items = Pagination.getAll(Collections.emptyMap(), itemsService::get);
 * }</pre>
 * <p>The second example uses {@code ItemsService}, {@code Pagination}, and
 * {@code Collections} from their respective packages. It blocks until all
 * pages have been fetched and holds the results in memory.</p>
 *
 * <p>IDs are appended to paths without encoding; delimiters and dot segments
 * can change the resulting URL. Provide IDs that resolve to one segment. The
 * server determines which operations are available for a given account, scope
 * and path. Consult the service interface for supported operations and query
 * parameters.</p>
 *
 * @see org.quelea.planningcenter.PlanningCenterClient
 * @see org.quelea.planningcenter.service.services
 */
package org.quelea.planningcenter.path.services;
