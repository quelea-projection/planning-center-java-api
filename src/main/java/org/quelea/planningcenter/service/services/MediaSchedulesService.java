package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.MediaSchedule;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

public interface MediaSchedulesService {
    @GET(".") Call<JSONAPIDocument<List<MediaSchedule>>> get();
    @GET(".") Call<JSONAPIDocument<List<MediaSchedule>>> get(@QueryMap Map<String, String> parameters);
}
