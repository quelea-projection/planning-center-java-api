package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.Map;
import org.quelea.planningcenter.model.services.LiveController;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

public interface LiveControllerService {
    @GET(".") Call<JSONAPIDocument<LiveController>> get();
    @GET(".") Call<JSONAPIDocument<LiveController>> get(@QueryMap Map<String, String> parameters);
}
