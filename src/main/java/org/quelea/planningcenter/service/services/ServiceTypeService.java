package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.ServiceType;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;

public interface ServiceTypeService {

    @GET(".")
    Call<JSONAPIDocument<ServiceType>> get();
    @GET(".") Call<JSONAPIDocument<ServiceType>> get(@QueryMap Map<String, String> parameters);
    @PATCH(".") Call<JSONAPIDocument<ServiceType>> update(@Body RequestBody document);
    @PATCH(".") Call<JSONAPIDocument<ServiceType>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    @DELETE(".") Call<Void> delete();
}
