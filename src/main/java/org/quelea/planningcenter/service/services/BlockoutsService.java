package org.quelea.planningcenter.service.services;
import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.model.services.Blockout;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.*;
/**
 * HTTP operations for blockouts.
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
    @GET(".") ApiCall<JSONAPIDocument<List<Blockout>>> get();
    /**
     * Retrieves a page of blockout resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") ApiCall<JSONAPIDocument<List<Blockout>>> get(@QueryMap Map<String, String> parameters);
    /**
     * Creates a blockout.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") ApiCall<JSONAPIDocument<Blockout>> create(@Body ApiRequestBody document);
}
