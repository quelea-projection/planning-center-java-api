package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.AttachmentService;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;

@AllArgsConstructor
public class AttachmentPath {

    private final Retrofit retrofit;

    /** Zoom operations are documented for media attachments. */
    public ZoomsPath zooms() { return new ZoomsPath(RetrofitUtil.appendPath(retrofit, "zooms/")); }
    public ZoomPath zoom(String id) { return new ZoomPath(RetrofitUtil.appendPath(retrofit, "zooms/" + id + "/")); }
    public AttachmentService api() {
        return retrofit.create(AttachmentService.class);
    }
}
