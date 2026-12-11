package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.Map;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.quelea.planningcenter.model.services.Schedule;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;
public interface ScheduleService {
    @GET(".") Call<JSONAPIDocument<Schedule>> get();
    @GET(".") Call<JSONAPIDocument<Schedule>> get(@QueryMap Map<String, String> parameters);
    /** The server accepts an empty JSON object or a partial-accept document. */
    @POST("accept") Call<ResponseBody> accept(@Body RequestBody document);
    @POST("decline") Call<ResponseBody> decline(@Body RequestBody document);
}
