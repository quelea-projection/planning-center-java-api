package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Key;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;

public interface KeyService {
    @GET(".")
    Call<JSONAPIDocument<Key>> get();
    @PATCH(".") Call<JSONAPIDocument<Key>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
}
