package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import java.util.Map;
import org.quelea.planningcenter.model.services.PlanPerson;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.QueryMap;
public interface PlanPersonService {
    @GET(".") Call<JSONAPIDocument<PlanPerson>> get();
    @GET(".") Call<JSONAPIDocument<PlanPerson>> get(@QueryMap Map<String, String> parameters);
    @PATCH(".") Call<JSONAPIDocument<PlanPerson>> update(@Body RequestBody document);
    @PATCH(".") Call<JSONAPIDocument<PlanPerson>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    @DELETE(".") Call<Void> delete();
}
