package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PlanService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class PlanPath {

    private final Retrofit retrofit;

    public AttendancesPath attendances() { return new AttendancesPath(RetrofitUtil.appendPath(retrofit, "attendances/")); }
    public AttendancePath attendance(String id) { return new AttendancePath(RetrofitUtil.appendPath(retrofit, "attendances/" + id + "/")); }
    public PlanNotePath note(String id) { return new PlanNotePath(RetrofitUtil.appendPath(retrofit, "notes/" + id + "/")); }
    public PlanPath nextPlan() { return new PlanPath(RetrofitUtil.appendPath(retrofit, "next_plan/")); }
    public PlanPath previousPlan() { return new PlanPath(RetrofitUtil.appendPath(retrofit, "previous_plan/")); }
    public LivesPath live() { return new LivesPath(RetrofitUtil.appendPath(retrofit, "live/")); }
    public LivePath live(String id) { return new LivePath(RetrofitUtil.appendPath(retrofit, "live/" + id + "/")); }
    public ContributorsPath contributors() { return new ContributorsPath(RetrofitUtil.appendPath(retrofit, "contributors/")); }
    public ContributorPath contributor(String id) { return new ContributorPath(RetrofitUtil.appendPath(retrofit, "contributors/" + id + "/")); }
    public SchedulesPath mySchedules() { return new SchedulesPath(RetrofitUtil.appendPath(retrofit, "my_schedules/")); }
    public PlanTimePath planTime(String id) { return new PlanTimePath(RetrofitUtil.appendPath(retrofit, "plan_times/" + id + "/")); }
    public PlanPath nextPlan(String id) { return new PlanPath(RetrofitUtil.appendPath(retrofit, "next_plan/" + id + "/")); }
    public PlanPath previousPlan(String id) { return new PlanPath(RetrofitUtil.appendPath(retrofit, "previous_plan/" + id + "/")); }
    public SchedulePath mySchedule(String id) { return new SchedulePath(RetrofitUtil.appendPath(retrofit, "my_schedules/" + id + "/")); }
    public SeriesPath series(String id) { return new SeriesPath(RetrofitUtil.appendPath(retrofit, "series/" + id + "/")); }
    public PlanNotesPath notes() {
        return new PlanNotesPath(RetrofitUtil.appendPath(retrofit, "notes/"));
    }

    public PlanTimesPath planTimes() {
        return new PlanTimesPath(RetrofitUtil.appendPath(retrofit, "plan_times/"));
    }

    public PlanPersonPath teamMember(String id) { return new PlanPersonPath(RetrofitUtil.appendPath(retrofit, "team_members/" + id + "/")); }
    public TeamsPath signupTeams() { return new TeamsPath(RetrofitUtil.appendPath(retrofit, "signup_teams/")); }
    public TeamPath signupTeam(String id) { return new TeamPath(RetrofitUtil.appendPath(retrofit, "signup_teams/" + id + "/")); }
    public TeamMembersPath teamMembers() {
        return new TeamMembersPath(RetrofitUtil.appendPath(retrofit, "team_members/"));
    }

    public AttachmentsPath allAttachments() { return new AttachmentsPath(RetrofitUtil.appendPath(retrofit, "all_attachments/")); }
    public AttachmentsPath attachments() {
        return new AttachmentsPath(RetrofitUtil.appendPath(retrofit, "attachments/"));
    }

    public AttachmentPath attachment(String id) {
        return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "attachments/" + id + "/"));
    }

    public ItemsPath items() {
        return new ItemsPath(RetrofitUtil.appendPath(retrofit, "items/"));
    }


    public ItemPath item(String id) {
        return new ItemPath(RetrofitUtil.appendPath(retrofit, "items/" + id + "/"));
    }

    public NeededPositionsPath neededPositions() { return new NeededPositionsPath(RetrofitUtil.appendPath(retrofit, "needed_positions/")); }
    public NeededPositionPath neededPosition(String id) { return new NeededPositionPath(RetrofitUtil.appendPath(retrofit, "needed_positions/" + id + "/")); }
    public SeriesPath series() { return new SeriesPath(RetrofitUtil.appendPath(retrofit, "series/")); }
    public PlanService api() {
        return retrofit.create(PlanService.class);
    }
}
