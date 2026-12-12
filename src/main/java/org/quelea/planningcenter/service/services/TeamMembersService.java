package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanPerson;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

public interface TeamMembersService {
    /** Creates a plan or template team member. */
    @POST(".") Call<JSONAPIDocument<PlanPerson>> create(@Body RequestBody document);
    @POST(".") Call<JSONAPIDocument<PlanPerson>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    @GET(".")
    Call<JSONAPIDocument<List<PlanPerson>>> get();

    @GET(".")
    Call<JSONAPIDocument<List<PlanPerson>>> get(@QueryMap Map<String, String> params);
}
