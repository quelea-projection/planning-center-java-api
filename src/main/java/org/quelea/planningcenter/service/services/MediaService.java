package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Media;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

public interface MediaService {
    /** Replaces all tags assigned to this resource. */
    @POST("assign_tags") Call<Void> assignTags(@Body RequestBody document);

    /** Archives immediately, or at the optional time in a MediaArchive document. */
    @POST("archive") Call<ResponseBody> archive(@Body RequestBody document);
    @POST("archive") Call<ResponseBody> archive();
    @POST("unarchive") Call<ResponseBody> unarchive();

    @GET(".")
    Call<JSONAPIDocument<Media>> get();
    @PATCH(".") Call<JSONAPIDocument<Media>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
}
