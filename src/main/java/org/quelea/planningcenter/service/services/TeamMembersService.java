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
    /** Creates a member on a plan; the template collection does not support creation. */
    @POST(".") Call<JSONAPIDocument<PlanPerson>> create(@Body RequestBody document);
    @GET(".")
    Call<JSONAPIDocument<List<PlanPerson>>> get();

    @GET(".")
    Call<JSONAPIDocument<List<PlanPerson>>> get(@QueryMap Map<String, String> params);
}
