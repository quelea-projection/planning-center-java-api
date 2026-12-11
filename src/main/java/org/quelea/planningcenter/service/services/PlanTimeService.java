package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.PlanTime;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;

public interface PlanTimeService {
    @GET(".") Call<JSONAPIDocument<PlanTime>> get();
    @PATCH(".") Call<JSONAPIDocument<PlanTime>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
}
