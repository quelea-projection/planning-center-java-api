package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanNote;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

public interface PlanNotesService {
    @GET(".") Call<JSONAPIDocument<List<PlanNote>>> get();
    @GET(".") Call<JSONAPIDocument<List<PlanNote>>> get(@QueryMap Map<String, String> params);
}
