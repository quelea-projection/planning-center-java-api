package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Song;
import retrofit2.Call;
import retrofit2.http.GET;

public interface SongService {
    @GET(".")
    Call<JSONAPIDocument<Song>> get();
}
