package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Organization;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;
import okhttp3.ResponseBody;
import java.util.Map;

public interface OrganizationService {

    /** Raw root plans response: the published schema describes Organization resources. */
    @GET("plans") Call<ResponseBody> plans(@QueryMap Map<String, String> parameters);
    /** Raw root plan response, pending confirmation of the documented response type. */
    @GET("plans/{id}") Call<ResponseBody> plan(@Path("id") String id, @QueryMap Map<String, String> parameters);
    @GET(".")
    Call<JSONAPIDocument<Organization>> get();
}
