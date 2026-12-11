package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.Email;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

public interface EmailsService {
    @GET(".") Call<JSONAPIDocument<List<Email>>> get();
    @GET(".") Call<JSONAPIDocument<List<Email>>> get(@QueryMap Map<String, String> parameters);
}
