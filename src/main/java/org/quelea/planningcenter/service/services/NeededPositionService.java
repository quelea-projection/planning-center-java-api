package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.NeededPosition;
import org.quelea.planningcenter.model.services.PlanTime;
import org.quelea.planningcenter.model.services.Team;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;
import java.util.Map;

public interface NeededPositionService {
    @GET(".") Call<JSONAPIDocument<NeededPosition>> get();
    @PATCH(".") Call<JSONAPIDocument<NeededPosition>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
    /** Team and time associations are documented under the series plan path. */
    @GET("team") Call<JSONAPIDocument<Team>> team();
    @GET("team/{id}") Call<JSONAPIDocument<Team>> teamById(@Path("id") String id);
    @GET("time") Call<JSONAPIDocument<PlanTime>> time();
    @GET("time/{id}") Call<JSONAPIDocument<PlanTime>> timeById(@Path("id") String id);
    @GET("time/{id}") Call<JSONAPIDocument<PlanTime>> timeById(@Path("id") String id, @QueryMap Map<String, String> parameters);
    @PATCH("time/{id}") Call<JSONAPIDocument<PlanTime>> updateTimeById(@Path("id") String id, @Body RequestBody document);
    @DELETE("time/{id}") Call<Void> deleteTimeById(@Path("id") String id);
}
