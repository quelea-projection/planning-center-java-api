package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PlanTemplateService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class PlanTemplatePath {
    private final Retrofit retrofit;
    public PlanTemplateService api() { return retrofit.create(PlanTemplateService.class); }
    public ItemsPath items() { return new ItemsPath(RetrofitUtil.appendPath(retrofit, "items/")); }
    public ItemPath item(String id) { return new ItemPath(RetrofitUtil.appendPath(retrofit, "items/" + id + "/")); }
    public PlanPersonPath teamMember(String id) { return new PlanPersonPath(RetrofitUtil.appendPath(retrofit, "team_members/" + id + "/")); }
    public PlanNotesPath notes() { return new PlanNotesPath(RetrofitUtil.appendPath(retrofit, "notes/")); }
    public PlanNotePath note(String id) { return new PlanNotePath(RetrofitUtil.appendPath(retrofit, "notes/" + id + "/")); }
    public TeamMembersPath teamMembers() { return new TeamMembersPath(RetrofitUtil.appendPath(retrofit, "team_members/")); }
}
