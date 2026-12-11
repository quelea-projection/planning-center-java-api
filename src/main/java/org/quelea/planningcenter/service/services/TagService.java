package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Tag;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;

public interface TagService {
    @GET(".") Call<JSONAPIDocument<Tag>> get();
    @GET(".") Call<JSONAPIDocument<Tag>> get(@QueryMap Map<String, String> parameters);
}
