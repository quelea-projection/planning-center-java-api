package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Arrangement;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import java.util.List;
import java.util.Map;
import retrofit2.http.QueryMap;

public interface ArrangementsService {
    @GET(".")
    Call<JSONAPIDocument<List<Arrangement>>> get();
    @GET(".")
    Call<JSONAPIDocument<List<Arrangement>>> get(@QueryMap Map<String, String> params);
    @POST(".") Call<JSONAPIDocument<Arrangement>> create(@Body RequestBody document);
    @POST(".") Call<JSONAPIDocument<Arrangement>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
