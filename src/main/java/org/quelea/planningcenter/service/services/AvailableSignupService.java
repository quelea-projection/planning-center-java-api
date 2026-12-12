package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.ResponseBody;
import org.quelea.planningcenter.model.services.AvailableSignup;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
/**
 * Retrofit operations for available signup.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 */
public interface AvailableSignupService {
    /**
     * Retrieves the available signup.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<AvailableSignup>> get();
}
