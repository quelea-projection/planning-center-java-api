package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Key;
import retrofit2.Call;
import retrofit2.http.GET;
import java.util.List;
import java.util.Map;
import retrofit2.http.QueryMap;

public interface KeysService {
    @GET(".")
    Call<JSONAPIDocument<List<Key>>> get();
    @GET(".")
    Call<JSONAPIDocument<List<Key>>> get(@QueryMap Map<String, String> params);
}
