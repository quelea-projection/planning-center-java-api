package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.ResponseBody;
import org.quelea.planningcenter.model.services.AvailableSignup;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
public interface AvailableSignupService {
    @GET(".") Call<JSONAPIDocument<AvailableSignup>> get();
}
