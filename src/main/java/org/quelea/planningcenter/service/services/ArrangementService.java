package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Arrangement;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;

public interface ArrangementService {
    @GET(".")
    Call<JSONAPIDocument<Arrangement>> get();
    @PATCH(".") Call<JSONAPIDocument<Arrangement>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
}
