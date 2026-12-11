package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.TagGroup;
import retrofit2.Call;
import retrofit2.http.GET;

public interface TagGroupService {
    @GET(".") Call<JSONAPIDocument<TagGroup>> get();
}
