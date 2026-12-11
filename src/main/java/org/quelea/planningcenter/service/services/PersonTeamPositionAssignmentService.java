package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.PersonTeamPositionAssignment;
import retrofit2.Call;
import retrofit2.http.*;
public interface PersonTeamPositionAssignmentService {
    @GET(".") Call<JSONAPIDocument<PersonTeamPositionAssignment>> get();
    @PATCH(".") Call<JSONAPIDocument<PersonTeamPositionAssignment>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
}
