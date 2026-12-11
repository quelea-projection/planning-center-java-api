package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.Zoom;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

public interface ZoomsService {
    @GET(".") Call<JSONAPIDocument<List<Zoom>>> get();
    @GET(".") Call<JSONAPIDocument<List<Zoom>>> get(@QueryMap Map<String, String> parameters);
    @POST(".") Call<JSONAPIDocument<Zoom>> create(@Body RequestBody document);
}
