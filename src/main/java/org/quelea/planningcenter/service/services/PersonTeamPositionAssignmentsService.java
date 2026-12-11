package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.PersonTeamPositionAssignment;
import retrofit2.Call;
import retrofit2.http.*;
public interface PersonTeamPositionAssignmentsService {
    @GET(".") Call<JSONAPIDocument<List<PersonTeamPositionAssignment>>> get();
    @GET(".") Call<JSONAPIDocument<List<PersonTeamPositionAssignment>>> get(@QueryMap Map<String, String> parameters);
    @POST(".") Call<JSONAPIDocument<PersonTeamPositionAssignment>> create(@Body RequestBody document);
}
