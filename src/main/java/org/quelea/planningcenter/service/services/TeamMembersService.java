package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanPerson;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

public interface TeamMembersService {
    @GET(".")
    Call<JSONAPIDocument<List<PlanPerson>>> get();

    @GET(".")
    Call<JSONAPIDocument<List<PlanPerson>>> get(@QueryMap Map<String, String> params);
}
