package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.TagGroup;
import org.quelea.planningcenter.model.services.Folder;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;

/**
 * Retrofit operations for tag group.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 */
public interface TagGroupService {
    /**
     * Creates the folder associated with this group, as listed in the Services OpenAPI.
     *
     * <p>HTTP POST <code>folder</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST("folder") Call<JSONAPIDocument<Folder>> createFolder(@Body RequestBody document);
    /**
     * Retrieves the tag group.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<TagGroup>> get();
    /**
     * Retrieves the tag group.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<TagGroup>> get(@QueryMap Map<String, String> parameters);
}
