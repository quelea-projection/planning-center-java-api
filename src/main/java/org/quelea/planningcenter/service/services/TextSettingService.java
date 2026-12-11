package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.TextSetting;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
public interface TextSettingService {
    @GET(".") Call<JSONAPIDocument<TextSetting>> get();
    @PATCH(".") Call<JSONAPIDocument<TextSetting>> update(@Body RequestBody document);
}
