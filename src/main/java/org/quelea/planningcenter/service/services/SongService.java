package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Song;
import org.quelea.planningcenter.model.services.Item;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.POST;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface SongService {
    /** Replaces all tags assigned to this resource. */
    @POST("assign_tags") Call<Void> assignTags(@Body RequestBody document);
    /** Restores an archived arrangement through its unscoped endpoint. */
    @POST("unscoped_arrangements/{arrangementId}/unarchive")
    Call<ResponseBody> unarchiveArrangement(@Path("arrangementId") String arrangementId);
    /** Returns the most recently scheduled item for the specified service type. */
    @GET("last_scheduled_item") Call<JSONAPIDocument<Item>> lastScheduledItem(@Query("service_type") String serviceTypeId);
    @GET(".")
    Call<JSONAPIDocument<Song>> get();
    @GET(".") Call<JSONAPIDocument<Song>> get(@QueryMap Map<String, String> parameters);
    @PATCH(".") Call<JSONAPIDocument<Song>> update(@Body RequestBody document);
    @PATCH(".") Call<JSONAPIDocument<Song>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    @DELETE(".") Call<Void> delete();
}
