package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanTemplate;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

public interface PlanTemplatesService {
    @GET(".") Call<JSONAPIDocument<List<PlanTemplate>>> get();
    @GET(".") Call<JSONAPIDocument<List<PlanTemplate>>> get(@QueryMap Map<String, String> params);
    default Call<JSONAPIDocument<PlanTemplate>> create(String name) {
        return createDocument(PlanTemplateWrite.name(null, name));
    }
    @POST(".") Call<JSONAPIDocument<PlanTemplate>> createDocument(@Body RequestBody document);
    @POST(".") Call<JSONAPIDocument<PlanTemplate>> createDocument(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
