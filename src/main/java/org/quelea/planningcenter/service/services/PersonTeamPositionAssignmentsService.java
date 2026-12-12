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
    @POST(".") Call<JSONAPIDocument<PersonTeamPositionAssignment>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    @GET("{id}/") Call<JSONAPIDocument<PersonTeamPositionAssignment>> get(@Path("id") String id);
    @GET("{id}/") Call<JSONAPIDocument<PersonTeamPositionAssignment>> get(@Path("id") String id, @QueryMap Map<String, String> parameters);
    @PATCH("{id}/") Call<JSONAPIDocument<PersonTeamPositionAssignment>> update(@Path("id") String id, @Body RequestBody document, @QueryMap Map<String, String> parameters);
    @DELETE("{id}/") Call<Void> delete(@Path("id") String id);
    /** Filters by preferred time IDs; include filter=time_preference_options in parameters. */
    @GET(".") Call<JSONAPIDocument<List<PersonTeamPositionAssignment>>> getByTimePreferences(@Query("time_preference_option_ids[]") List<String> optionIds, @QueryMap Map<String, String> parameters);
}
