package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.PersonTeamPositionAssignment;
import retrofit2.Call;
import retrofit2.http.*;
import java.util.Map;
public interface PersonTeamPositionAssignmentService {
    @GET(".") Call<JSONAPIDocument<PersonTeamPositionAssignment>> get();
    @GET(".") Call<JSONAPIDocument<PersonTeamPositionAssignment>> get(@QueryMap Map<String, String> parameters);
    @PATCH(".") Call<JSONAPIDocument<PersonTeamPositionAssignment>> update(@Body RequestBody document);
    @PATCH(".") Call<JSONAPIDocument<PersonTeamPositionAssignment>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    @DELETE(".") Call<Void> delete();
}
