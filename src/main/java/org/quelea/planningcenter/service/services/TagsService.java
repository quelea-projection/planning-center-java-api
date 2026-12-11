package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.Tag;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

public interface TagsService {
    @GET(".") Call<JSONAPIDocument<List<Tag>>> get();
    @GET(".") Call<JSONAPIDocument<List<Tag>>> get(@QueryMap Map<String, String> params);
}
