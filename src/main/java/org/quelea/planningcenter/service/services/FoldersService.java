package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Folder;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.Map;
import java.util.List;

public interface FoldersService {

    @GET("?include=service_types")
    Call<JSONAPIDocument<List<Folder>>> get();

    default Call<JSONAPIDocument<List<Folder>>> get(Map<String, String> paramsMap) {
        Map<String, String> params = new java.util.LinkedHashMap<>(paramsMap);
        params.putIfAbsent("include", "service_types");
        return getWithParams(params);
    }

    @GET(".")
    Call<JSONAPIDocument<List<Folder>>> getWithParams(@QueryMap Map<String, String> paramsMap);
    @POST(".") Call<JSONAPIDocument<Folder>> create(@Body RequestBody document);
    @POST(".") Call<JSONAPIDocument<Folder>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
