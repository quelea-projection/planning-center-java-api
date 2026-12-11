package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanNoteCategory;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

public interface PlanNoteCategoriesService {
    @GET(".") Call<JSONAPIDocument<List<PlanNoteCategory>>> get();
    @GET(".") Call<JSONAPIDocument<List<PlanNoteCategory>>> get(@QueryMap Map<String, String> params);
}
