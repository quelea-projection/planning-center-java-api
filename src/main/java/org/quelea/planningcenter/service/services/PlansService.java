package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Plan;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

public interface PlansService {

    @GET("?include=contributors,my_schedules,plan_times,series")
    Call<JSONAPIDocument<List<Plan>>> get();

    default Call<JSONAPIDocument<List<Plan>>> get(Map<String, String> paramsMap) {
        Map<String, String> params = new java.util.LinkedHashMap<>(paramsMap);
        params.putIfAbsent("include", "contributors,my_schedules,plan_times,series");
        return getWithParams(params);
    }

    @GET(".")
    Call<JSONAPIDocument<List<Plan>>> getWithParams(@QueryMap Map<String, String> paramsMap);
    @POST(".") Call<JSONAPIDocument<Plan>> create(@Body RequestBody document);
    @POST(".") Call<JSONAPIDocument<Plan>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
