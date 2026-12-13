package org.quelea.planningcenter.service.webhooks;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.webhooks.AvailableEvent;
import org.quelea.planningcenter.model.webhooks.WebhookOrganization;
import org.quelea.planningcenter.model.webhooks.WebhookSubscription;
import org.quelea.planningcenter.model.webhooks.WebhookEvent;
import org.quelea.planningcenter.model.webhooks.WebhookDelivery;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.ApiResponseBody;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.PATCH;
import org.quelea.planningcenter.http.annotation.DELETE;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.Path;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.List;
import java.util.Map;

/**
 * HTTP operations for webhooks.
 *
 * <p>Obtain an instance with {@link org.quelea.planningcenter.PlanningCenterClient#webhooks()}. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 */
public interface WebhooksService {
    /**
     * Retrieves organization.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<WebhookOrganization>> organization();
    /**
     * Retrieves organization.
     *
     * <p>HTTP GET <code>{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("{id}") ApiCall<JSONAPIDocument<WebhookOrganization>> organization(@Path("id") String id);
    /**
     * Retrieves available events.
     *
     * <p>HTTP GET <code>available_events</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("available_events") ApiCall<JSONAPIDocument<List<AvailableEvent>>> availableEvents();
    /**
     * Retrieves available events.
     *
     * <p>HTTP GET <code>available_events</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("available_events") ApiCall<JSONAPIDocument<List<AvailableEvent>>> availableEvents(@QueryMap Map<String, String> parameters);
    /**
     * Retrieves subscriptions.
     *
     * <p>HTTP GET <code>webhook_subscriptions</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("webhook_subscriptions") ApiCall<JSONAPIDocument<List<WebhookSubscription>>> subscriptions();
    /**
     * Retrieves subscriptions.
     *
     * <p>HTTP GET <code>webhook_subscriptions</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("webhook_subscriptions") ApiCall<JSONAPIDocument<List<WebhookSubscription>>> subscriptions(@QueryMap Map<String, String> parameters);
    /**
     * Retrieves subscription.
     *
     * <p>HTTP GET <code>webhook_subscriptions/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("webhook_subscriptions/{id}") ApiCall<JSONAPIDocument<WebhookSubscription>> subscription(@Path("id") String id);
    /**
     * Performs the create subscription operation.
     *
     * <p>HTTP POST <code>webhook_subscriptions</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST("webhook_subscriptions") ApiCall<JSONAPIDocument<WebhookSubscription>> createSubscription(@Body ApiRequestBody document);
    /**
     * Performs the update subscription operation.
     *
     * <p>HTTP PATCH <code>webhook_subscriptions/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH("webhook_subscriptions/{id}") ApiCall<JSONAPIDocument<WebhookSubscription>> updateSubscription(@Path("id") String id, @Body ApiRequestBody document);
    /**
     * Performs the delete subscription operation.
     *
     * <p>HTTP DELETE <code>webhook_subscriptions/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call with no response body
     */
    @DELETE("webhook_subscriptions/{id}") ApiCall<Void> deleteSubscription(@Path("id") String id);
    /**
     * Performs the rotate secret operation.
     *
     * <p>HTTP POST <code>webhook_subscriptions/{id}/rotate_secret</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning the raw response body
     */
    @POST("webhook_subscriptions/{id}/rotate_secret") ApiCall<ApiResponseBody> rotateSecret(@Path("id") String id);
    /**
     * Retrieves events.
     *
     * <p>HTTP GET <code>webhook_subscriptions/{subscription}/events</code>, relative to the URL of this service.</p>
     * @param subscription value substituted for the <code>subscription</code> path parameter
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("webhook_subscriptions/{subscription}/events") ApiCall<JSONAPIDocument<List<WebhookEvent>>> events(@Path("subscription") String subscription, @QueryMap Map<String, String> parameters);
    /**
     * Retrieves event.
     *
     * <p>HTTP GET <code>webhook_subscriptions/{subscription}/events/{event}</code>, relative to the URL of this service.</p>
     * @param subscription value substituted for the <code>subscription</code> path parameter
     * @param event value substituted for the <code>event</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("webhook_subscriptions/{subscription}/events/{event}") ApiCall<JSONAPIDocument<WebhookEvent>> event(@Path("subscription") String subscription, @Path("event") String event);
    /**
     * Performs the ignore event operation.
     *
     * <p>HTTP POST <code>webhook_subscriptions/{subscription}/events/{event}/ignore</code>, relative to the URL of this service.</p>
     * @param subscription value substituted for the <code>subscription</code> path parameter
     * @param event value substituted for the <code>event</code> path parameter
     * @return an unexecuted call returning the raw response body
     */
    @POST("webhook_subscriptions/{subscription}/events/{event}/ignore") ApiCall<ApiResponseBody> ignoreEvent(@Path("subscription") String subscription, @Path("event") String event);
    /**
     * Performs the redeliver event operation.
     *
     * <p>HTTP POST <code>webhook_subscriptions/{subscription}/events/{event}/redeliver</code>, relative to the URL of this service.</p>
     * @param subscription value substituted for the <code>subscription</code> path parameter
     * @param event value substituted for the <code>event</code> path parameter
     * @return an unexecuted call returning the raw response body
     */
    @POST("webhook_subscriptions/{subscription}/events/{event}/redeliver") ApiCall<ApiResponseBody> redeliverEvent(@Path("subscription") String subscription, @Path("event") String event);
    /**
     * Retrieves deliveries.
     *
     * <p>HTTP GET <code>webhook_subscriptions/{subscription}/events/{event}/deliveries</code>, relative to the URL of this service.</p>
     * @param subscription value substituted for the <code>subscription</code> path parameter
     * @param event value substituted for the <code>event</code> path parameter
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("webhook_subscriptions/{subscription}/events/{event}/deliveries") ApiCall<JSONAPIDocument<List<WebhookDelivery>>> deliveries(@Path("subscription") String subscription, @Path("event") String event, @QueryMap Map<String, String> parameters);
    /**
     * Retrieves delivery.
     *
     * <p>HTTP GET <code>webhook_subscriptions/{subscription}/events/{event}/deliveries/{delivery}</code>, relative to the URL of this service.</p>
     * @param subscription value substituted for the <code>subscription</code> path parameter
     * @param event value substituted for the <code>event</code> path parameter
     * @param delivery value substituted for the <code>delivery</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("webhook_subscriptions/{subscription}/events/{event}/deliveries/{delivery}") ApiCall<JSONAPIDocument<WebhookDelivery>> delivery(@Path("subscription") String subscription, @Path("event") String event, @Path("delivery") String delivery);
}
