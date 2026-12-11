package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.Map;
import org.quelea.planningcenter.model.services.Chat;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

public interface ChatService {
    @GET(".") Call<JSONAPIDocument<Chat>> get();
    @GET(".") Call<JSONAPIDocument<Chat>> get(@QueryMap Map<String, String> parameters);
}
