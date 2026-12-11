package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.ItemAssignment;
import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.GET;

public interface ItemAssignmentService {
    @GET(".") Call<JSONAPIDocument<ItemAssignment>> get();
    @DELETE(".") Call<Void> delete();
}
