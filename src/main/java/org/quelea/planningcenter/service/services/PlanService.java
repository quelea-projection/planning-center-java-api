package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Plan;
import org.quelea.planningcenter.model.services.PlanImportMetadata;
import retrofit2.Call;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;

public interface PlanService {

    @GET(".")
    Call<JSONAPIDocument<Plan>> get();
    @PATCH(".") Call<JSONAPIDocument<Plan>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
    @POST("import") Call<JSONAPIDocument<PlanImportMetadata>> importPlan(@Body RequestBody document);
    @POST("item_reorder") Call<Void> reorderItems(@Body RequestBody document);
}
