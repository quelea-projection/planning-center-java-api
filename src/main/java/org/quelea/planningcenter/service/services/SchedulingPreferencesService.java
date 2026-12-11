package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.SchedulingPreference;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

public interface SchedulingPreferencesService {
    @GET(".") Call<JSONAPIDocument<List<SchedulingPreference>>> get();
    @GET(".") Call<JSONAPIDocument<List<SchedulingPreference>>> get(@QueryMap Map<String, String> parameters);
}
