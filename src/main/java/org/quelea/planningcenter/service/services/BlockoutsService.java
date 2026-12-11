package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.Blockout;
import retrofit2.Call;
import retrofit2.http.*;
public interface BlockoutsService {
    @GET(".") Call<JSONAPIDocument<List<Blockout>>> get();
    @GET(".") Call<JSONAPIDocument<List<Blockout>>> get(@QueryMap Map<String, String> parameters);
    @POST(".") Call<JSONAPIDocument<Blockout>> create(@Body RequestBody document);
}
