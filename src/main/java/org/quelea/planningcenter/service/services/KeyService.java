package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Key;
import retrofit2.Call;
import retrofit2.http.GET;

public interface KeyService {
    @GET(".")
    Call<JSONAPIDocument<Key>> get();
}
