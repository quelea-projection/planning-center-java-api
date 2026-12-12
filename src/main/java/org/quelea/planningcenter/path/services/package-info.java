/**
 * Navigation through the Planning Center Services API.
 *
 * <p>Start with {@link org.quelea.planningcenter.PlanningCenterClient#services()},
 * then follow the methods for the resource and scope you need. A path object
 * describes a URL; it does not make an HTTP request. Its {@code api()} method
 * returns a Retrofit service whose methods create calls. Execute a call
 * synchronously or enqueue it to send the request.
 *
 * <p>For example, to request the items in a particular plan:
 * <pre>{@code
 * PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken(
 *         "application-id", "secret");
 * retrofit2.Response<?> response = client.services()
 *         .serviceType("service-type-id")
 *         .plan("plan-id")
 *         .items().api().get().execute();
 * if (!response.isSuccessful()) {
 *     // Inspect response.code() and response.errorBody() as needed.
 *     if (response.errorBody() != null) response.errorBody().close();
 * }
 * }</pre>
 * The example's synchronous {@code execute()} can throw {@link java.io.IOException}.
 * IDs are appended to paths without encoding; delimiters and dot segments
 * can change the resulting URL. Provide IDs that resolve to one segment. API
 * authorization and the availability of a particular route depend on the
 * Planning Center account and the path's scope. Refer to each service interface
 * for supported operations and query parameters.
 *
 * @see org.quelea.planningcenter.PlanningCenterClient
 * @see org.quelea.planningcenter.service.services
 */
package org.quelea.planningcenter.path.services;
