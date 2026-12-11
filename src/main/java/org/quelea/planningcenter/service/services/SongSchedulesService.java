package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.SongSchedule;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

public interface SongSchedulesService {
    @GET(".") Call<JSONAPIDocument<List<SongSchedule>>> get();
    @GET(".") Call<JSONAPIDocument<List<SongSchedule>>> get(@QueryMap Map<String, String> parameters);
}
