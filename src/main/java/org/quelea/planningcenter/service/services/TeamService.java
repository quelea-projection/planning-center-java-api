package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Team;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.POST;
public interface TeamService {
    @GET(".") Call<JSONAPIDocument<Team>> get();
    @GET(".") Call<JSONAPIDocument<Team>> get(@QueryMap Map<String, String> parameters);
    @POST("archive") Call<ResponseBody> archive();
    @POST("unarchive") Call<ResponseBody> unarchive();
}
