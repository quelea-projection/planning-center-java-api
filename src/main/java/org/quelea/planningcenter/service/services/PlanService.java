package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Plan;
import retrofit2.Call;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface PlanService {

    @GET(".")
    Call<JSONAPIDocument<Plan>> get();
    @POST("item_reorder") Call<Void> reorderItems(@Body RequestBody document);
}
