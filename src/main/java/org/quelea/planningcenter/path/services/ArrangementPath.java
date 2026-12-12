package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;
import org.quelea.planningcenter.service.services.ArrangementService;

@AllArgsConstructor
public class ArrangementPath {
    private final Retrofit retrofit;

    public ArrangementSectionsPath sections() { return new ArrangementSectionsPath(RetrofitUtil.appendPath(retrofit, "sections/")); }
    public KeysPath keys() { return new KeysPath(RetrofitUtil.appendPath(retrofit, "keys/")); }
    public KeyPath key(String id) { return new KeyPath(RetrofitUtil.appendPath(retrofit, "keys/" + id + "/")); }
    public AttachmentsPath attachments() { return new AttachmentsPath(RetrofitUtil.appendPath(retrofit, "attachments/")); }
    public AttachmentPath attachment(String id) { return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "attachments/" + id + "/")); }
    public TagPath tag(String id) { return new TagPath(RetrofitUtil.appendPath(retrofit, "tags/" + id + "/")); }
    public TagsPath tags() { return new TagsPath(RetrofitUtil.appendPath(retrofit, "tags/")); }
    public ArrangementService api() { return retrofit.create(ArrangementService.class); }
}
