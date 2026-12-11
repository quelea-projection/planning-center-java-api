package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Item;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.Map;
import java.util.List;

public interface ItemsService {

    @GET("?include=arrangement,item_notes,item_times,key,media,selected_attachment,song")
    Call<JSONAPIDocument<List<Item>>> get();

    default Call<JSONAPIDocument<List<Item>>> get(Map<String, String> paramsMap) {
        Map<String, String> params = new java.util.LinkedHashMap<>(paramsMap);
        params.putIfAbsent("include", "arrangement,item_notes,item_times,key,media,selected_attachment,song");
        return getWithParams(params);
    }

    @GET(".")
    Call<JSONAPIDocument<List<Item>>> getWithParams(@QueryMap Map<String, String> paramsMap);
    @POST(".") Call<JSONAPIDocument<Item>> create(@Body RequestBody document);
    @POST(".") Call<JSONAPIDocument<Item>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
