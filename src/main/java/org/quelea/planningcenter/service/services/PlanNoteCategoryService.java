package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanNoteCategory;
import retrofit2.Call;
import retrofit2.http.GET;

public interface PlanNoteCategoryService {
    @GET(".") Call<JSONAPIDocument<PlanNoteCategory>> get();
}
