package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.CustomSlide;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.Map;
import java.util.List;

public interface CustomSlidesService {
    /** Creation is documented for plan items. */
    @POST(".") Call<JSONAPIDocument<CustomSlide>> create(@Body RequestBody document);

    @GET(".")
    Call<JSONAPIDocument<List<CustomSlide>>> get();

    @GET(".")
    Call<JSONAPIDocument<List<CustomSlide>>> get(@QueryMap Map<String, String> paramsMap);
}
