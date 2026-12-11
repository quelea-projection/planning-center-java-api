package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.BlockoutDate;
import retrofit2.Call;
import retrofit2.http.*;
public interface BlockoutDateService {
    @GET(".") Call<JSONAPIDocument<BlockoutDate>> get();
}
