package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.BlockoutDate;
import retrofit2.Call;
import retrofit2.http.*;
public interface BlockoutDatesService {
    @GET(".") Call<JSONAPIDocument<List<BlockoutDate>>> get();
    @GET(".") Call<JSONAPIDocument<List<BlockoutDate>>> get(@QueryMap Map<String, String> parameters);
}
