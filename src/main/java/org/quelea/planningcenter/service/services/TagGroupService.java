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

public interface TagGroupService {
    /** Creates the folder associated with this group, as listed in the Services OpenAPI. */
    @POST("folder") Call<JSONAPIDocument<Folder>> createFolder(@Body RequestBody document);
    @GET(".") Call<JSONAPIDocument<TagGroup>> get();
    @GET(".") Call<JSONAPIDocument<TagGroup>> get(@QueryMap Map<String, String> parameters);
}
