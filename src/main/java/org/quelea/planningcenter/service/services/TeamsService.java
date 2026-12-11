package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Team;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.*;
import java.util.List;
import java.util.Map;
public interface TeamsService {
    @GET(".") Call<JSONAPIDocument<List<Team>>> get();
    @GET(".") Call<JSONAPIDocument<List<Team>>> get(@QueryMap Map<String, String> parameters);
    /** Create via a service type. The root collection is listed in OpenAPI but not in the vertex reference. */
    @POST(".") Call<JSONAPIDocument<Team>> create(@Body RequestBody document);
    @POST(".") Call<JSONAPIDocument<Team>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
