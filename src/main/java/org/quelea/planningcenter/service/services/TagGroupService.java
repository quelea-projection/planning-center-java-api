package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.TagGroup;
import org.quelea.planningcenter.model.services.Folder;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.Map;

/**
 * HTTP operations for tag group.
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
    @POST("folder") ApiCall<JSONAPIDocument<Folder>> createFolder(@Body ApiRequestBody document);
    /**
     * Retrieves the tag group.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<TagGroup>> get();
    /**
     * Retrieves the tag group.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<TagGroup>> get(@QueryMap Map<String, String> parameters);
}
