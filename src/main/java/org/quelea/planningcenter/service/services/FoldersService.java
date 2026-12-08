package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Folder;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import java.util.List;

public interface FoldersService {

    @GET("?include=service_types")
    Call<JSONAPIDocument<List<Folder>>> get();

    @GET("?include=service_types")
    Call<JSONAPIDocument<List<Folder>>> get(@QueryMap Map<String, String> paramsMap);
}
