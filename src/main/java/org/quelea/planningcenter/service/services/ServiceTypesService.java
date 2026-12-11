package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.ServiceType;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.Map;
import java.util.List;

public interface ServiceTypesService {

    @GET("?include=time_preference_options")
    Call<JSONAPIDocument<List<ServiceType>>> get();

    default Call<JSONAPIDocument<List<ServiceType>>> get(Map<String, String> paramsMap) {
        Map<String, String> params = new java.util.LinkedHashMap<>(paramsMap);
        params.putIfAbsent("include", "time_preference_options");
        return getWithParams(params);
    }

    @GET(".")
    Call<JSONAPIDocument<List<ServiceType>>> getWithParams(@QueryMap Map<String, String> paramsMap);
    @POST(".") Call<JSONAPIDocument<ServiceType>> create(@Body RequestBody document);
    @POST(".") Call<JSONAPIDocument<ServiceType>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
