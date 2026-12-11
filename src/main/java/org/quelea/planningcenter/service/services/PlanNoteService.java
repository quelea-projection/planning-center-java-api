package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanNote;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;

public interface PlanNoteService {
    @GET(".") Call<JSONAPIDocument<PlanNote>> get();
    @PATCH(".") Call<JSONAPIDocument<PlanNote>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
}
