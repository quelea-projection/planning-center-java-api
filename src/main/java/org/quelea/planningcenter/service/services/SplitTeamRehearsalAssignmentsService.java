package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.model.services.SplitTeamRehearsalAssignment;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.QueryMap;

/**
 * HTTP operations for split team rehearsal assignments.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see SplitTeamRehearsalAssignmentWrite
 */
public interface SplitTeamRehearsalAssignmentsService {
    /**
     * Retrieves a page of split team rehearsal assignment resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") ApiCall<JSONAPIDocument<List<SplitTeamRehearsalAssignment>>> get();
    /**
     * Retrieves a page of split team rehearsal assignment resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") ApiCall<JSONAPIDocument<List<SplitTeamRehearsalAssignment>>> get(@QueryMap Map<String, String> parameters);
    /**
     * Creates a split team rehearsal assignment.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") ApiCall<JSONAPIDocument<SplitTeamRehearsalAssignment>> create(@Body ApiRequestBody document);
}
