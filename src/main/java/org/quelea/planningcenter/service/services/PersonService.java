package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.Person;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.POST;
import retrofit2.http.PATCH;
public interface PersonService {
    @POST("collapse_service_types") Call<Void> collapseServiceTypes(@Body RequestBody document);
    @POST("expand_service_types") Call<Void> expandServiceTypes(@Body RequestBody document);
    /** Replaces all tags assigned to this resource. */
    @POST("assign_tags") Call<Void> assignTags(@Body RequestBody document);
    @GET(".") Call<JSONAPIDocument<Person>> get();
    @GET(".") Call<JSONAPIDocument<Person>> get(@QueryMap Map<String, String> parameters);
    @PATCH(".") Call<JSONAPIDocument<Person>> update(@Body RequestBody document);
    @PATCH(".") Call<JSONAPIDocument<Person>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
