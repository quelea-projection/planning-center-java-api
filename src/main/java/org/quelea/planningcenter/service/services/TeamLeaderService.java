package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.Map;
import org.quelea.planningcenter.model.services.TeamLeader;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

public interface TeamLeaderService {
    @GET(".") Call<JSONAPIDocument<TeamLeader>> get();
    @GET(".") Call<JSONAPIDocument<TeamLeader>> get(@QueryMap Map<String, String> parameters);
}
