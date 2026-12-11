package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.quelea.planningcenter.model.services.Live;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;

public interface LiveService {
    @GET(".") Call<JSONAPIDocument<Live>> get();
    @PATCH(".") Call<JSONAPIDocument<Live>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
    @POST("go_to_next_item") Call<ResponseBody> goToNextItem();
    @POST("go_to_previous_item") Call<ResponseBody> goToPreviousItem();
    @POST("toggle_control") Call<ResponseBody> toggleControl();
}
