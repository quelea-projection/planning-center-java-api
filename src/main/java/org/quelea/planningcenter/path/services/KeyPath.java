package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;
import org.quelea.planningcenter.service.services.KeyService;

@AllArgsConstructor
public class KeyPath {
    private final Retrofit retrofit;

    public AttachmentsPath attachments() { return new AttachmentsPath(RetrofitUtil.appendPath(retrofit, "attachments/")); }
    public AttachmentPath attachment(String id) { return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "attachments/" + id + "/")); }
    public KeyService api() { return retrofit.create(KeyService.class); }
}
