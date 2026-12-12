package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.TeamPosition;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
public interface TeamPositionService {
    @GET(".") Call<JSONAPIDocument<TeamPosition>> get();
    @GET(".") Call<JSONAPIDocument<TeamPosition>> get(@QueryMap Map<String, String> parameters);
}
