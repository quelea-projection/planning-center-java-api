package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.ServiceType;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

public interface ServiceTypeService {

    @GET(".")
    Call<JSONAPIDocument<ServiceType>> get();
    @GET(".") Call<JSONAPIDocument<ServiceType>> get(@QueryMap Map<String, String> parameters);
    @PATCH(".") Call<JSONAPIDocument<ServiceType>> update(@Body RequestBody document);
    @PATCH(".") Call<JSONAPIDocument<ServiceType>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    @DELETE(".") Call<Void> delete();
    /** Creates multiple plans. The documentation does not specify the action's JSON envelope; the caller supplies it. */
    @POST("create_plans") Call<ResponseBody> createPlans(@Body RequestBody document);
}
