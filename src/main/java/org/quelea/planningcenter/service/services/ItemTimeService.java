package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.ItemTime;
import retrofit2.Call;
import retrofit2.http.GET;
/**
 * Retrofit operations for item time.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 */
public interface ItemTimeService {
    /**
     * Retrieves the item time at the current path.
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<ItemTime>> get();
}
