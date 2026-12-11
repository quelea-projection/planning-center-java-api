package org.quelea.planningcenter.service.webhooks;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.webhooks.AvailableEvent;
import org.quelea.planningcenter.model.webhooks.WebhookOrganization;
import org.quelea.planningcenter.model.webhooks.WebhookSubscription;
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

public interface WebhooksService {
    @GET(".") Call<JSONAPIDocument<WebhookOrganization>> organization();
    @GET("{id}") Call<JSONAPIDocument<WebhookOrganization>> organization(@Path("id") String id);
    @GET("available_events") Call<JSONAPIDocument<List<AvailableEvent>>> availableEvents();
    @GET("available_events") Call<JSONAPIDocument<List<AvailableEvent>>> availableEvents(@QueryMap Map<String, String> parameters);
    @GET("webhook_subscriptions") Call<JSONAPIDocument<List<WebhookSubscription>>> subscriptions();
    @GET("webhook_subscriptions") Call<JSONAPIDocument<List<WebhookSubscription>>> subscriptions(@QueryMap Map<String, String> parameters);
    @GET("webhook_subscriptions/{id}") Call<JSONAPIDocument<WebhookSubscription>> subscription(@Path("id") String id);
    @POST("webhook_subscriptions") Call<JSONAPIDocument<WebhookSubscription>> createSubscription(@Body RequestBody document);
    @PATCH("webhook_subscriptions/{id}") Call<JSONAPIDocument<WebhookSubscription>> updateSubscription(@Path("id") String id, @Body RequestBody document);
    @DELETE("webhook_subscriptions/{id}") Call<Void> deleteSubscription(@Path("id") String id);
    @POST("webhook_subscriptions/{id}/rotate_secret") Call<ResponseBody> rotateSecret(@Path("id") String id);
}
