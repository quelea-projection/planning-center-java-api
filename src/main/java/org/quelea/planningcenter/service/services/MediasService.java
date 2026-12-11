package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Media;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.Map;
import java.util.List;

public interface MediasService {

    @GET("?include=attachments")
    Call<JSONAPIDocument<List<Media>>> get();

    default Call<JSONAPIDocument<List<Media>>> get(Map<String, String> paramsMap) {
        Map<String, String> params = new java.util.LinkedHashMap<>(paramsMap);
        params.putIfAbsent("include", "attachments");
        return getWithParams(params);
    }

    @GET(".")
    Call<JSONAPIDocument<List<Media>>> getWithParams(@QueryMap Map<String, String> paramsMap);
    @POST(".") Call<JSONAPIDocument<Media>> create(@Body RequestBody document);
    @POST(".") Call<JSONAPIDocument<Media>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
