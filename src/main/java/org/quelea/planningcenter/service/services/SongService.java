package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Song;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;

public interface SongService {
    @GET(".")
    Call<JSONAPIDocument<Song>> get();
    @PATCH(".") Call<JSONAPIDocument<Song>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
}
