package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;
import org.quelea.planningcenter.service.services.SongService;

@AllArgsConstructor
public class SongPath {
    private final Retrofit retrofit;

    public SongSchedulesPath schedules() { return new SongSchedulesPath(RetrofitUtil.appendPath(retrofit, "song_schedules/")); }
    public SongSchedulePath schedule(String id) { return new SongSchedulePath(RetrofitUtil.appendPath(retrofit, "song_schedules/" + id + "/")); }
    /** Includes archived arrangements so they can be found for restoration. */
    public ArrangementsPath unscopedArrangements() { return new ArrangementsPath(RetrofitUtil.appendPath(retrofit, "unscoped_arrangements/")); }
    public ArrangementPath unscopedArrangement(String id) { return new ArrangementPath(RetrofitUtil.appendPath(retrofit, "unscoped_arrangements/" + id + "/")); }
    public ArrangementsPath arrangements() { return new ArrangementsPath(RetrofitUtil.appendPath(retrofit, "arrangements/")); }
    public ArrangementPath arrangement(String id) { return new ArrangementPath(RetrofitUtil.appendPath(retrofit, "arrangements/" + id + "/")); }
    public AttachmentsPath attachments() { return new AttachmentsPath(RetrofitUtil.appendPath(retrofit, "attachments/")); }
    public AttachmentPath attachment(String id) { return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "attachments/" + id + "/")); }
    public TagPath tag(String id) { return new TagPath(RetrofitUtil.appendPath(retrofit, "tags/" + id + "/")); }
    public TagsPath tags() { return new TagsPath(RetrofitUtil.appendPath(retrofit, "tags/")); }
    public ItemPath lastScheduledItem(String id) { return new ItemPath(RetrofitUtil.appendPath(retrofit, "last_scheduled_item/" + id + "/")); }
    public SongService api() { return retrofit.create(SongService.class); }
}
