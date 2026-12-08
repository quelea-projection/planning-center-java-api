package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.ServiceType;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import java.util.List;

public interface ServiceTypesService {

    @GET("?include=time_preference_options")
    Call<JSONAPIDocument<List<ServiceType>>> get();

    @GET("?include=time_preference_options")
    Call<JSONAPIDocument<List<ServiceType>>> get(@QueryMap Map<String, String> paramsMap);
}
