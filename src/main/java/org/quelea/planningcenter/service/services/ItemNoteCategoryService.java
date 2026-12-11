package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.ItemNoteCategory;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ItemNoteCategoryService {
    @GET(".") Call<JSONAPIDocument<ItemNoteCategory>> get();
}
