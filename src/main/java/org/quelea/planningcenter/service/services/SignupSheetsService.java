package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.SignupSheet;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
public interface SignupSheetsService {
    @GET(".") Call<JSONAPIDocument<List<SignupSheet>>> get();
    @GET(".") Call<JSONAPIDocument<List<SignupSheet>>> get(@QueryMap Map<String, String> parameters);
}
