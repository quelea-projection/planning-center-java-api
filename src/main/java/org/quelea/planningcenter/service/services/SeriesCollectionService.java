package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.Series;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
public interface SeriesCollectionService {
    @GET(".") Call<JSONAPIDocument<List<Series>>> get();
    @GET(".") Call<JSONAPIDocument<List<Series>>> get(@QueryMap Map<String, String> parameters);
}
