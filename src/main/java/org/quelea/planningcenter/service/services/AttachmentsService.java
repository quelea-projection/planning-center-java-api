package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Attachment;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Path;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.Map;
import java.util.List;

public interface AttachmentsService {

    @GET(".")
    Call<JSONAPIDocument<List<Attachment>>> get();

    @GET(".")
    Call<JSONAPIDocument<List<Attachment>>> get(@QueryMap Map<String, String> paramsMap);
    @POST(".") Call<JSONAPIDocument<Attachment>> create(@Body RequestBody document);
    @POST(".") Call<JSONAPIDocument<Attachment>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    @GET("{id}/") Call<JSONAPIDocument<Attachment>> getById(@Path("id") String id);
    @GET("{id}/") Call<JSONAPIDocument<Attachment>> getById(@Path("id") String id, @QueryMap Map<String, String> parameters);
    @PATCH("{id}/") Call<JSONAPIDocument<Attachment>> updateById(@Path("id") String id, @Body RequestBody document);
    @PATCH("{id}/") Call<JSONAPIDocument<Attachment>> updateById(@Path("id") String id, @Body RequestBody document, @QueryMap Map<String, String> parameters);
    @DELETE("{id}/") Call<Void> deleteById(@Path("id") String id);
}
