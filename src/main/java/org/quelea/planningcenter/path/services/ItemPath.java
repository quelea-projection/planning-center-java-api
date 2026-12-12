package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ItemService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ItemPath {

    private final Retrofit retrofit;

    public ItemAssignmentsPath itemAssignments() { return new ItemAssignmentsPath(RetrofitUtil.appendPath(retrofit, "item_assignments/")); }
    public ItemAssignmentPath itemAssignment(String id) { return new ItemAssignmentPath(RetrofitUtil.appendPath(retrofit, "item_assignments/" + id + "/")); }
    public ItemNotesPath itemNotes() { return new ItemNotesPath(RetrofitUtil.appendPath(retrofit, "item_notes/")); }
    public ItemNotePath itemNote(String id) { return new ItemNotePath(RetrofitUtil.appendPath(retrofit, "item_notes/" + id + "/")); }
    public ItemTimesPath itemTimes() { return new ItemTimesPath(RetrofitUtil.appendPath(retrofit, "item_times/")); }
    public ItemTimePath itemTime(String id) { return new ItemTimePath(RetrofitUtil.appendPath(retrofit, "item_times/" + id + "/")); }
    public SongPath song(String id) { return new SongPath(RetrofitUtil.appendPath(retrofit, "song/" + id + "/")); }
    public ArrangementPath arrangement(String id) { return new ArrangementPath(RetrofitUtil.appendPath(retrofit, "arrangement/" + id + "/")); }
    public KeyPath key(String id) { return new KeyPath(RetrofitUtil.appendPath(retrofit, "key/" + id + "/")); }
    public AttachmentPath selectedAttachment(String id) { return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "selected_attachment/" + id + "/")); }
    public AttachmentPath selectedBackground(String id) { return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "selected_background/" + id + "/")); }
    public SongPath song() { return new SongPath(RetrofitUtil.appendPath(retrofit, "song/")); }
    public ArrangementPath arrangement() { return new ArrangementPath(RetrofitUtil.appendPath(retrofit, "arrangement/")); }
    public KeyPath key() { return new KeyPath(RetrofitUtil.appendPath(retrofit, "key/")); }
    public MediaPath associatedMedia() { return new MediaPath(RetrofitUtil.appendPath(retrofit, "media/")); }
    public AttachmentPath selectedAttachment() { return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "selected_attachment/")); }
    public AttachmentPath selectedBackground() { return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "selected_background/")); }
    public AttachmentsPath attachments() {
        return new AttachmentsPath(RetrofitUtil.appendPath(retrofit, "attachments/"));
    }

    public AttachmentPath attachment(String id) {
        return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "attachments/" + id + "/"));
    }

    public CustomSlidePath customSlide(String id) { return new CustomSlidePath(RetrofitUtil.appendPath(retrofit, "custom_slides/" + id + "/")); }
    public CustomSlidesPath customSlides() {
        return new CustomSlidesPath(RetrofitUtil.appendPath(retrofit, "custom_slides/"));
    }

    public MediasPath media() {
        return new MediasPath(RetrofitUtil.appendPath(retrofit, "media/"));
    }

    public MediaPath media(String id) {
        return new MediaPath(RetrofitUtil.appendPath(retrofit, "media/" + id + "/"));
    }

    public ItemService api() {
        return retrofit.create(ItemService.class);
    }
}
