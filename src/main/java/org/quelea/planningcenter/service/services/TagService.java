package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Tag;
import retrofit2.Call;
import retrofit2.http.GET;

public interface TagService {
    @GET(".") Call<JSONAPIDocument<Tag>> get();
}
