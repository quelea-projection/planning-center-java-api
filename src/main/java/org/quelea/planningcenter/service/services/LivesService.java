package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.Live;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

public interface LivesService {
    @GET(".") Call<JSONAPIDocument<List<Live>>> get();
    @GET(".") Call<JSONAPIDocument<List<Live>>> get(@QueryMap Map<String, String> parameters);
    /** Creation is listed for series plans in the vertex reference. */
    @POST(".") Call<JSONAPIDocument<Live>> create(@Body RequestBody document);
}
