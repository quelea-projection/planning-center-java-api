package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Arrangement;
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

public interface ArrangementService {
    /** Replaces all tags assigned to this resource. */
    @POST("assign_tags") Call<Void> assignTags(@Body RequestBody document);
    @POST("archive") Call<ResponseBody> archive();
    /**
     * Calls the URL listed by the reference. The same reference says restoration
     * must use unscoped arrangements, so server behavior requires verification.
     */
    @POST("unarchive") Call<ResponseBody> unarchive();
    @GET(".")
    Call<JSONAPIDocument<Arrangement>> get();
    @GET(".") Call<JSONAPIDocument<Arrangement>> get(@QueryMap Map<String, String> parameters);
    @PATCH(".") Call<JSONAPIDocument<Arrangement>> update(@Body RequestBody document);
    @PATCH(".") Call<JSONAPIDocument<Arrangement>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    @DELETE(".") Call<Void> delete();
}
