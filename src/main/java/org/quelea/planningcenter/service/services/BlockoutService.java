package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.Blockout;
import retrofit2.Call;
import retrofit2.http.*;
public interface BlockoutService {
    @GET(".") Call<JSONAPIDocument<Blockout>> get();
    @PATCH(".") Call<JSONAPIDocument<Blockout>> update(@Body RequestBody document);
    @DELETE(".") Call<Void> delete();
}
