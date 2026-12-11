package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.Map;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.CustomSlide;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.QueryMap;

public interface CustomSlideService {
    @GET(".") Call<JSONAPIDocument<CustomSlide>> get();
    @GET(".") Call<JSONAPIDocument<CustomSlide>> get(@QueryMap Map<String, String> parameters);
    @PATCH(".") Call<JSONAPIDocument<CustomSlide>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
}
