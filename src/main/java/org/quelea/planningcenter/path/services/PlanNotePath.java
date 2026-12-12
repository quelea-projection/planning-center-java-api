package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PlanNoteService;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;

@AllArgsConstructor
public class PlanNotePath {
    private final Retrofit retrofit;
    public PlanNoteCategoryPath category(String id) { return new PlanNoteCategoryPath(RetrofitUtil.appendPath(retrofit, "plan_note_category/" + id + "/")); }
    public PlanNoteCategoryPath category() {
        return new PlanNoteCategoryPath(RetrofitUtil.appendPath(retrofit, "plan_note_category/"));
    }
    public PlanNoteService api() { return retrofit.create(PlanNoteService.class); }
}
