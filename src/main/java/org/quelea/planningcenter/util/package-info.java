/**
 * Optional helpers for common API and webhook workflows.
 *
 * <p>{@link org.quelea.planningcenter.util.Pagination} collects all pages of an
 * offset-paginated collection synchronously. For rate-limited reads,
 * {@link org.quelea.planningcenter.util.RateLimitRetry} offers explicit,
 * bounded retries of GET requests. Neither helper runs automatically: callers
 * choose when to use them and should account for blocking and memory usage.
 *
 * <p>{@link org.quelea.planningcenter.util.WebhookAuthenticity} verifies a
 * webhook signature against the original request bytes.
 * {@link org.quelea.planningcenter.util.RetrofitUtil} is a lower-level helper
 * for building Retrofit clients at related URLs.
 */
package org.quelea.planningcenter.util;
