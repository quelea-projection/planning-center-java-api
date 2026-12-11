package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.Map;
import org.quelea.planningcenter.model.services.Contributor;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
public interface ContributorService {
    @GET(".") Call<JSONAPIDocument<Contributor>> get();
    @GET(".") Call<JSONAPIDocument<Contributor>> get(@QueryMap Map<String,String> parameters);
}
