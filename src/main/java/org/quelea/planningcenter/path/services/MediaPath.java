package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.MediaService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class MediaPath {

    private final Retrofit retrofit;

    public MediaSchedulesPath schedules() { return new MediaSchedulesPath(RetrofitUtil.appendPath(retrofit, "media_schedules/")); }
    public MediaSchedulePath schedule(String id) { return new MediaSchedulePath(RetrofitUtil.appendPath(retrofit, "media_schedules/" + id + "/")); }

    public AttachmentsPath attachments() {
        return new AttachmentsPath(RetrofitUtil.appendPath(retrofit, "attachments/"));
    }

    public AttachmentPath attachment(String id) {
        return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "attachments/" + id + "/"));
    }

    public TagPath tag(String id) { return new TagPath(RetrofitUtil.appendPath(retrofit, "tags/" + id + "/")); }
    public TagsPath tags() { return new TagsPath(RetrofitUtil.appendPath(retrofit, "tags/")); }
    public MediaService api() {
        return retrofit.create(MediaService.class);
    }
}
