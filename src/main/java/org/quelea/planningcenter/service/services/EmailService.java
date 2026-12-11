package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.Map;
import org.quelea.planningcenter.model.services.Email;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

public interface EmailService {
    @GET(".") Call<JSONAPIDocument<Email>> get();
    @GET(".") Call<JSONAPIDocument<Email>> get(@QueryMap Map<String, String> parameters);
}
