package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.ItemNoteCategory;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

public interface ItemNoteCategoriesService {
    @GET(".") Call<JSONAPIDocument<List<ItemNoteCategory>>> get();
    @GET(".") Call<JSONAPIDocument<List<ItemNoteCategory>>> get(@QueryMap Map<String, String> parameters);
}
