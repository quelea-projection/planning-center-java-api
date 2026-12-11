package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.Map;
import org.quelea.planningcenter.model.services.SchedulingPreference;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

public interface SchedulingPreferenceService {
    @GET(".") Call<JSONAPIDocument<SchedulingPreference>> get();
    @GET(".") Call<JSONAPIDocument<SchedulingPreference>> get(@QueryMap Map<String, String> parameters);
}
