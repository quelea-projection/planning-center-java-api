package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.SignupSheetMetadata;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
public interface SignupSheetMetadataCollectionService {
    @GET(".") Call<JSONAPIDocument<List<SignupSheetMetadata>>> get();
    @GET(".") Call<JSONAPIDocument<List<SignupSheetMetadata>>> get(@QueryMap Map<String, String> parameters);
}
