package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Item;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;

public interface ItemService {

    @GET(".")
    Call<JSONAPIDocument<Item>> get();
    @GET(".") Call<JSONAPIDocument<Item>> get(@QueryMap Map<String, String> parameters);
    @PATCH(".") Call<JSONAPIDocument<Item>> update(@Body RequestBody document);
    @PATCH(".") Call<JSONAPIDocument<Item>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    @DELETE(".") Call<Void> delete();
}
