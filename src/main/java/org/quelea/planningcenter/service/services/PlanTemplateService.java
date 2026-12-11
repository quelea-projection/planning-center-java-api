package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanTemplate;
import org.quelea.planningcenter.model.services.PlanImportMetadata;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.POST;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;

public interface PlanTemplateService {
    @GET(".") Call<JSONAPIDocument<PlanTemplate>> get();
    @GET(".") Call<JSONAPIDocument<PlanTemplate>> get(@QueryMap Map<String, String> parameters);
    @PATCH(".") Call<JSONAPIDocument<PlanTemplate>> update(@Body RequestBody document);
    @PATCH(".") Call<JSONAPIDocument<PlanTemplate>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    @DELETE(".") Call<Void> delete();
    @POST("import") Call<JSONAPIDocument<PlanImportMetadata>> importPlan(@Body RequestBody document);
    @POST("item_reorder") Call<Void> reorderItems(@Body RequestBody document);
}
