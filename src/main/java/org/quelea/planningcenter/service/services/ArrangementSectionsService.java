package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.ArrangementSections;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;

public interface ArrangementSectionsService {
    @GET(".") Call<JSONAPIDocument<List<ArrangementSections>>> get();
    @GET(".") Call<JSONAPIDocument<List<ArrangementSections>>> get(@QueryMap Map<String, String> parameters);
    @GET("{id}/") Call<JSONAPIDocument<ArrangementSections>> get(@Path("id") String id);
}
