package org.quelea.planningcenter.service.current;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.current.CurrentOrganization;
import org.quelea.planningcenter.model.current.CurrentPerson;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

public interface CurrentService {
    @GET(".") Call<JSONAPIDocument<CurrentOrganization>> organization();
    @GET("{id}") Call<JSONAPIDocument<CurrentOrganization>> organization(@Path("id") String id);
    @GET("me") Call<JSONAPIDocument<CurrentPerson>> me();
    @GET("people") Call<JSONAPIDocument<List<CurrentPerson>>> people();
    @GET("people") Call<JSONAPIDocument<List<CurrentPerson>>> people(@QueryMap Map<String, String> parameters);
    @GET("people/{id}") Call<JSONAPIDocument<CurrentPerson>> person(@Path("id") String id);
    @GET("people/{id}/organization") Call<JSONAPIDocument<CurrentOrganization>> personOrganization(@Path("id") String id);
}
