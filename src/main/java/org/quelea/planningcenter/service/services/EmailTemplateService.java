package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.quelea.planningcenter.model.services.EmailTemplate;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;

public interface EmailTemplateService {
    @GET(".") Call<JSONAPIDocument<EmailTemplate>> get();
    @PATCH(".") Call<JSONAPIDocument<EmailTemplate>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
    /** Renders the template for a person; returns the unmodified action response. */
    @POST("render") Call<ResponseBody> render(@Body RequestBody document);
}
