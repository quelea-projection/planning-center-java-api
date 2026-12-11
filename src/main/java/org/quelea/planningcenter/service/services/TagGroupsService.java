package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.TagGroup;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

public interface TagGroupsService {
    @GET(".") Call<JSONAPIDocument<List<TagGroup>>> get();
    @GET(".") Call<JSONAPIDocument<List<TagGroup>>> get(@QueryMap Map<String, String> params);
}
