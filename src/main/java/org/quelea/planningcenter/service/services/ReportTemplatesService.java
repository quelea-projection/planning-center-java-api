package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.ReportTemplate;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

public interface ReportTemplatesService {
    @GET(".") Call<JSONAPIDocument<List<ReportTemplate>>> get();
    @GET(".") Call<JSONAPIDocument<List<ReportTemplate>>> get(@QueryMap Map<String, String> parameters);
}
