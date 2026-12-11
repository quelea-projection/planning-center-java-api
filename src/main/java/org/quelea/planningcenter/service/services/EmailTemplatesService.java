package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.EmailTemplate;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

public interface EmailTemplatesService {
    @GET(".") Call<JSONAPIDocument<List<EmailTemplate>>> get();
    @GET(".") Call<JSONAPIDocument<List<EmailTemplate>>> get(@QueryMap Map<String, String> parameters);
    @POST(".") Call<JSONAPIDocument<EmailTemplate>> create(@Body RequestBody document);
}
