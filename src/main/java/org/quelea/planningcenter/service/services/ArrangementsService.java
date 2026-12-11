package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Arrangement;
import retrofit2.Call;
import retrofit2.http.GET;
import java.util.List;
import java.util.Map;
import retrofit2.http.QueryMap;

public interface ArrangementsService {
    @GET(".")
    Call<JSONAPIDocument<List<Arrangement>>> get();
    @GET(".")
    Call<JSONAPIDocument<List<Arrangement>>> get(@QueryMap Map<String, String> params);
}
