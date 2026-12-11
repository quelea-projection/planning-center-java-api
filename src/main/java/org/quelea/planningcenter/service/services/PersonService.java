package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.Person;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PATCH;
public interface PersonService {
    /** Replaces all tags assigned to this resource. */
    @POST("assign_tags") Call<Void> assignTags(@Body RequestBody document);
    @GET(".") Call<JSONAPIDocument<Person>> get();
    @PATCH(".") Call<JSONAPIDocument<Person>> update(@Body RequestBody document);
}
