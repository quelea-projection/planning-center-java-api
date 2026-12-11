package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.Schedule;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
public interface SchedulesService {
    @GET(".") Call<JSONAPIDocument<List<Schedule>>> get();
    @GET(".") Call<JSONAPIDocument<List<Schedule>>> get(@QueryMap Map<String, String> parameters);
}
