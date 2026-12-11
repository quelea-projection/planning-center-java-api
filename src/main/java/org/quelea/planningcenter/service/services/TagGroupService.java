package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.TagGroup;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;

public interface TagGroupService {
    @GET(".") Call<JSONAPIDocument<TagGroup>> get();
    @GET(".") Call<JSONAPIDocument<TagGroup>> get(@QueryMap Map<String, String> parameters);
}
