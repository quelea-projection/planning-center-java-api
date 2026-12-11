package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.TextSetting;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
public interface TextSettingsService {
    @GET(".") Call<JSONAPIDocument<List<TextSetting>>> get();
    @GET(".") Call<JSONAPIDocument<List<TextSetting>>> get(@QueryMap Map<String, String> parameters);
}
