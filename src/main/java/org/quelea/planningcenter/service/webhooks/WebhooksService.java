package org.quelea.planningcenter.service.webhooks;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.webhooks.AvailableEvent;
import org.quelea.planningcenter.model.webhooks.WebhookOrganization;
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
}
