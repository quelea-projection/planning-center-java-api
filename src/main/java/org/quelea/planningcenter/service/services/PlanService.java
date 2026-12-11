package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Plan;
import org.quelea.planningcenter.model.services.PlanImportMetadata;
import retrofit2.Call;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.POST;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;

public interface PlanService {

    @GET(".")
    Call<JSONAPIDocument<Plan>> get();
    @GET(".") Call<JSONAPIDocument<Plan>> get(@QueryMap Map<String, String> parameters);
    @PATCH(".") Call<JSONAPIDocument<Plan>> update(@Body RequestBody document);
    @PATCH(".") Call<JSONAPIDocument<Plan>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    @DELETE(".") Call<Void> delete();
    /** Autoschedule returns the raw response; request shape is subject to the reference ambiguity. */
    @POST("autoschedule") Call<ResponseBody> autoschedule(@Body RequestBody document);
    @POST("import") Call<JSONAPIDocument<PlanImportMetadata>> importPlan(@Body RequestBody document);
    @POST("item_reorder") Call<Void> reorderItems(@Body RequestBody document);
}
