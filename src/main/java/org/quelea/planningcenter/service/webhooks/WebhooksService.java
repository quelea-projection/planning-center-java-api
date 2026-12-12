package org.quelea.planningcenter.service.webhooks;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.webhooks.AvailableEvent;
import org.quelea.planningcenter.model.webhooks.WebhookOrganization;
import org.quelea.planningcenter.model.webhooks.WebhookSubscription;
import org.quelea.planningcenter.model.webhooks.WebhookEvent;
import org.quelea.planningcenter.model.webhooks.WebhookDelivery;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

/**
 * Retrofit operations for webhooks.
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
    @GET(".") Call<JSONAPIDocument<WebhookOrganization>> organization();
    /**
     * Retrieves organization.
     *
     * <p>HTTP GET <code>{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("{id}") Call<JSONAPIDocument<WebhookOrganization>> organization(@Path("id") String id);
    /**
     * Retrieves available events.
     *
     * <p>HTTP GET <code>available_events</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("available_events") Call<JSONAPIDocument<List<AvailableEvent>>> availableEvents();
    /**
     * Retrieves available events.
     *
     * <p>HTTP GET <code>available_events</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("available_events") Call<JSONAPIDocument<List<AvailableEvent>>> availableEvents(@QueryMap Map<String, String> parameters);
    /**
     * Retrieves subscriptions.
     *
     * <p>HTTP GET <code>webhook_subscriptions</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("webhook_subscriptions") Call<JSONAPIDocument<List<WebhookSubscription>>> subscriptions();
    /**
     * Retrieves subscriptions.
     *
     * <p>HTTP GET <code>webhook_subscriptions</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("webhook_subscriptions") Call<JSONAPIDocument<List<WebhookSubscription>>> subscriptions(@QueryMap Map<String, String> parameters);
    /**
     * Retrieves subscription.
     *
     * <p>HTTP GET <code>webhook_subscriptions/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("webhook_subscriptions/{id}") Call<JSONAPIDocument<WebhookSubscription>> subscription(@Path("id") String id);
    /**
     * Performs the create subscription operation.
     *
     * <p>HTTP POST <code>webhook_subscriptions</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST("webhook_subscriptions") Call<JSONAPIDocument<WebhookSubscription>> createSubscription(@Body RequestBody document);
    /**
     * Performs the update subscription operation.
     *
     * <p>HTTP PATCH <code>webhook_subscriptions/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH("webhook_subscriptions/{id}") Call<JSONAPIDocument<WebhookSubscription>> updateSubscription(@Path("id") String id, @Body RequestBody document);
    /**
     * Performs the delete subscription operation.
     *
     * <p>HTTP DELETE <code>webhook_subscriptions/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call with no response body
     */
    @DELETE("webhook_subscriptions/{id}") Call<Void> deleteSubscription(@Path("id") String id);
    /**
     * Performs the rotate secret operation.
     *
     * <p>HTTP POST <code>webhook_subscriptions/{id}/rotate_secret</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning the raw response body
     */
    @POST("webhook_subscriptions/{id}/rotate_secret") Call<ResponseBody> rotateSecret(@Path("id") String id);
    /**
     * Retrieves events.
     *
     * <p>HTTP GET <code>webhook_subscriptions/{subscription}/events</code>, relative to the URL of this service.</p>
     * @param subscription value substituted for the <code>subscription</code> path parameter
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("webhook_subscriptions/{subscription}/events") Call<JSONAPIDocument<List<WebhookEvent>>> events(@Path("subscription") String subscription, @QueryMap Map<String, String> parameters);
    /**
     * Retrieves event.
     *
     * <p>HTTP GET <code>webhook_subscriptions/{subscription}/events/{event}</code>, relative to the URL of this service.</p>
     * @param subscription value substituted for the <code>subscription</code> path parameter
     * @param event value substituted for the <code>event</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("webhook_subscriptions/{subscription}/events/{event}") Call<JSONAPIDocument<WebhookEvent>> event(@Path("subscription") String subscription, @Path("event") String event);
    /**
     * Performs the ignore event operation.
     *
     * <p>HTTP POST <code>webhook_subscriptions/{subscription}/events/{event}/ignore</code>, relative to the URL of this service.</p>
     * @param subscription value substituted for the <code>subscription</code> path parameter
     * @param event value substituted for the <code>event</code> path parameter
     * @return an unexecuted call returning the raw response body
     */
    @POST("webhook_subscriptions/{subscription}/events/{event}/ignore") Call<ResponseBody> ignoreEvent(@Path("subscription") String subscription, @Path("event") String event);
    /**
     * Performs the redeliver event operation.
     *
     * <p>HTTP POST <code>webhook_subscriptions/{subscription}/events/{event}/redeliver</code>, relative to the URL of this service.</p>
     * @param subscription value substituted for the <code>subscription</code> path parameter
     * @param event value substituted for the <code>event</code> path parameter
     * @return an unexecuted call returning the raw response body
     */
    @POST("webhook_subscriptions/{subscription}/events/{event}/redeliver") Call<ResponseBody> redeliverEvent(@Path("subscription") String subscription, @Path("event") String event);
    /**
     * Retrieves deliveries.
     *
     * <p>HTTP GET <code>webhook_subscriptions/{subscription}/events/{event}/deliveries</code>, relative to the URL of this service.</p>
     * @param subscription value substituted for the <code>subscription</code> path parameter
     * @param event value substituted for the <code>event</code> path parameter
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("webhook_subscriptions/{subscription}/events/{event}/deliveries") Call<JSONAPIDocument<List<WebhookDelivery>>> deliveries(@Path("subscription") String subscription, @Path("event") String event, @QueryMap Map<String, String> parameters);
    /**
     * Retrieves delivery.
     *
     * <p>HTTP GET <code>webhook_subscriptions/{subscription}/events/{event}/deliveries/{delivery}</code>, relative to the URL of this service.</p>
     * @param subscription value substituted for the <code>subscription</code> path parameter
     * @param event value substituted for the <code>event</code> path parameter
     * @param delivery value substituted for the <code>delivery</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("webhook_subscriptions/{subscription}/events/{event}/deliveries/{delivery}") Call<JSONAPIDocument<WebhookDelivery>> delivery(@Path("subscription") String subscription, @Path("event") String event, @Path("delivery") String delivery);
}
