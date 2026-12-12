package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.LiveController;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

public interface LiveControllersService {
    @GET(".") Call<JSONAPIDocument<List<LiveController>>> get();
    @GET(".") Call<JSONAPIDocument<List<LiveController>>> get(@QueryMap Map<String, String> parameters);
}
