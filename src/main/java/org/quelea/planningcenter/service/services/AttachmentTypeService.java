package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.AttachmentType;
import retrofit2.Call;
import retrofit2.http.GET;

public interface AttachmentTypeService {
    @GET(".") Call<JSONAPIDocument<AttachmentType>> get();
}
