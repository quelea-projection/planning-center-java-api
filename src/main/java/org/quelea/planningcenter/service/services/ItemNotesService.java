package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.ItemNote;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

public interface ItemNotesService {
    @GET(".") Call<JSONAPIDocument<List<ItemNote>>> get();
    @GET(".") Call<JSONAPIDocument<List<ItemNote>>> get(@QueryMap Map<String, String> parameters);
    /** Creation is documented for plan item notes and requires an item note category. */
    @POST(".") Call<JSONAPIDocument<ItemNote>> create(@Body RequestBody document);
}
