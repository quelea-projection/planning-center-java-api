package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.AttachmentActivity;
import org.quelea.planningcenter.model.services.Attachment;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.Call;
import retrofit2.http.POST;

public interface AttachmentService {

    @GET(".") Call<JSONAPIDocument<Attachment>> get();
    /** Supports sparse fields, includes and blank_pages for page-order responses. */
    @GET(".") Call<JSONAPIDocument<Attachment>> get(@QueryMap Map<String, String> parameters);
    @PATCH(".") Call<JSONAPIDocument<Attachment>> update(@Body RequestBody document);
    @PATCH(".") Call<JSONAPIDocument<Attachment>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    @DELETE(".") Call<Void> delete();

    @POST("open")
    Call<JSONAPIDocument<AttachmentActivity>> open();

    @POST("preview")
    Call<JSONAPIDocument<AttachmentActivity>> preview();
}
