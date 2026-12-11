package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.Zoom;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;

public interface ZoomService {
    @GET(".") Call<JSONAPIDocument<Zoom>> get();
    @PATCH(".") Call<JSONAPIDocument<Zoom>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
}
