package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Song;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.http.Path;

public interface SongService {
    /** Replaces all tags assigned to this resource. */
    @POST("assign_tags") Call<Void> assignTags(@Body RequestBody document);
    /** Restores an archived arrangement through its unscoped endpoint. */
    @POST("unscoped_arrangements/{arrangementId}/unarchive")
    Call<ResponseBody> unarchiveArrangement(@Path("arrangementId") String arrangementId);
    @GET(".")
    Call<JSONAPIDocument<Song>> get();
    @PATCH(".") Call<JSONAPIDocument<Song>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
}
