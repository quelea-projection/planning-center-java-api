package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.ItemNote;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;

public interface ItemNoteService {
    @GET(".") Call<JSONAPIDocument<ItemNote>> get();
    @PATCH(".") Call<JSONAPIDocument<ItemNote>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
}
