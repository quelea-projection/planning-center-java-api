/**
 * Planning Center API client and entry point.
 *
 * <p>Create a {@link org.quelea.planningcenter.PlanningCenterClient} with an
 * OAuth token or a personal access token, then navigate Services paths to a
 * Retrofit service. Calls are lazy: execute or enqueue them, check the HTTP
 * status and handle network failures before consuming a response. Collection
 * operations return one page unless explicitly traversed with
 * {@link org.quelea.planningcenter.util.Pagination}.</p>
 *
 * <p>The raw request method provides access to endpoints without a typed wrapper.
 * Each Planning Center application's permissions and API version still apply.</p>
 */
package org.quelea.planningcenter;
