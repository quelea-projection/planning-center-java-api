package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Attachment;
import retrofit2.Call;
import retrofit2.http.GET;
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
}
