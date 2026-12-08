package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.CustomSlide;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import java.util.List;

public interface CustomSlidesService {

    @GET(".")
    Call<JSONAPIDocument<List<CustomSlide>>> get();

    @GET(".")
    Call<JSONAPIDocument<List<CustomSlide>>> get(@QueryMap Map<String, String> paramsMap);
}
