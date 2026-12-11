package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanTime;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

public interface PlanTimesService {
    @GET(".")
    Call<JSONAPIDocument<List<PlanTime>>> get();

    @GET(".")
    Call<JSONAPIDocument<List<PlanTime>>> get(@QueryMap Map<String, String> params);
    @POST(".") Call<JSONAPIDocument<PlanTime>> create(@Body RequestBody document);
}
