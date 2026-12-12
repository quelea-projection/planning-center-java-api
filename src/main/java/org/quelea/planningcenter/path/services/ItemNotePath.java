package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ItemNoteService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ItemNotePath {
    private final Retrofit retrofit;
    /** The category association is documented under the last scheduled item route. */
    public ItemNoteCategoryPath category(String id) { return new ItemNoteCategoryPath(RetrofitUtil.appendPath(retrofit, "item_note_category/" + id + "/")); }
    public ItemNoteCategoryPath category() { return new ItemNoteCategoryPath(RetrofitUtil.appendPath(retrofit, "item_note_category/")); }
    public ItemNoteService api() { return retrofit.create(ItemNoteService.class); }
}
