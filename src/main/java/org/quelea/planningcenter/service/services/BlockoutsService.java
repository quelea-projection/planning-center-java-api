package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.Blockout;
import retrofit2.Call;
import retrofit2.http.*;
/**
 * Retrofit operations for blockouts.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see BlockoutWrite
 */
public interface BlockoutsService {
    /**
     * Retrieves a page of blockout resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") Call<JSONAPIDocument<List<Blockout>>> get();
    /**
     * Retrieves a page of blockout resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") Call<JSONAPIDocument<List<Blockout>>> get(@QueryMap Map<String, String> parameters);
    /**
     * Creates a blockout.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") Call<JSONAPIDocument<Blockout>> create(@Body RequestBody document);
}
