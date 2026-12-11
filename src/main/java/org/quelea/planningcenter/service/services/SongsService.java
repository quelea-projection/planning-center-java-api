package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Song;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.Map;
import java.util.List;

public interface SongsService {

    @GET(".")
    Call<JSONAPIDocument<List<Song>>> get();

    @GET(".")
    Call<JSONAPIDocument<List<Song>>> get(@QueryMap Map<String, String> paramsMap);
    @POST(".") Call<JSONAPIDocument<Song>> create(@Body RequestBody document);
    @POST(".") Call<JSONAPIDocument<Song>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
