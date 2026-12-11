package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.SplitTeamRehearsalAssignment;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;

public interface SplitTeamRehearsalAssignmentService {
    @GET(".") Call<JSONAPIDocument<SplitTeamRehearsalAssignment>> get();
    @PATCH(".") Call<JSONAPIDocument<SplitTeamRehearsalAssignment>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
}
