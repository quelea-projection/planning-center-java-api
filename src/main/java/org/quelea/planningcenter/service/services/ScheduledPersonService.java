package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.ResponseBody;
import org.quelea.planningcenter.model.services.ScheduledPerson;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
public interface ScheduledPersonService {
    @GET(".") Call<JSONAPIDocument<ScheduledPerson>> get();
}
