package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.PlanService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

/**
 * Navigation and service access for a Services plan.
 *
 * <p>A common starting point is {@link ServiceTypePath#plan(String)}. Use
 * {@link #items()} for the plan's order of service, {@link #notes()} for its
 * notes, and {@link #planTimes()} for its times. {@link #api()} exposes
 * operations on the plan itself. Navigating does not send a request; execute
 * or enqueue the call returned by the selected service.</p>
 */
public class PlanPath {

    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public PlanPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }

    /**
     * Navigates to the attendances path at {@code attendances/} relative to this path.
     *
     * @return the attendances path scoped to the resulting URL
     */
    public AttendancesPath attendances() { return new AttendancesPath(RetrofitUtil.appendPath(retrofit, "attendances/")); }
    /**
     * Navigates to the attendance path at {@code attendances/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the attendance path scoped to the resulting URL
     */
    public AttendancePath attendance(String id) { return new AttendancePath(RetrofitUtil.appendPath(retrofit, "attendances/" + id + "/")); }
    /**
     * Navigates to the plan note path at {@code notes/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan note path scoped to the resulting URL
     */
    public PlanNotePath note(String id) { return new PlanNotePath(RetrofitUtil.appendPath(retrofit, "notes/" + id + "/")); }
    /**
     * Navigates to the next-plan association at {@code next_plan/} relative to this plan.
     *
     * @return a path whose service reads the associated next plan
     */
    public PlanPath nextPlan() { return new PlanPath(RetrofitUtil.appendPath(retrofit, "next_plan/")); }
    /**
     * Navigates to the previous-plan association at {@code previous_plan/} relative to this plan.
     *
     * @return a path whose service reads the associated previous plan
     */
    public PlanPath previousPlan() { return new PlanPath(RetrofitUtil.appendPath(retrofit, "previous_plan/")); }
    /**
     * Navigates to the lives path at {@code live/} relative to this path.
     *
     * @return the lives path scoped to the resulting URL
     */
    public LivesPath live() { return new LivesPath(RetrofitUtil.appendPath(retrofit, "live/")); }
    /**
     * Navigates to the live path at {@code live/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the live path scoped to the resulting URL
     */
    public LivePath live(String id) { return new LivePath(RetrofitUtil.appendPath(retrofit, "live/" + id + "/")); }
    /**
     * Navigates to the contributors path at {@code contributors/} relative to this path.
     *
     * @return the contributors path scoped to the resulting URL
     */
    public ContributorsPath contributors() { return new ContributorsPath(RetrofitUtil.appendPath(retrofit, "contributors/")); }
    /**
     * Navigates to the contributor path at {@code contributors/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the contributor path scoped to the resulting URL
     */
    public ContributorPath contributor(String id) { return new ContributorPath(RetrofitUtil.appendPath(retrofit, "contributors/" + id + "/")); }
    /**
     * Navigates to the authenticated person's schedules for this plan at {@code my_schedules/}.
     *
     * @return the current person's schedule collection for this plan
     */
    public SchedulesPath mySchedules() { return new SchedulesPath(RetrofitUtil.appendPath(retrofit, "my_schedules/")); }
    /**
     * Navigates to the plan time path at {@code plan_times/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan time path scoped to the resulting URL
     */
    public PlanTimePath planTime(String id) { return new PlanTimePath(RetrofitUtil.appendPath(retrofit, "plan_times/" + id + "/")); }
    /**
     * Navigates to the plan path at {@code next_plan/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath nextPlan(String id) { return new PlanPath(RetrofitUtil.appendPath(retrofit, "next_plan/" + id + "/")); }
    /**
     * Navigates to the plan path at {@code previous_plan/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath previousPlan(String id) { return new PlanPath(RetrofitUtil.appendPath(retrofit, "previous_plan/" + id + "/")); }
    /**
     * Navigates to the schedule path at {@code my_schedules/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the schedule path scoped to the resulting URL
     */
    public SchedulePath mySchedule(String id) { return new SchedulePath(RetrofitUtil.appendPath(retrofit, "my_schedules/" + id + "/")); }
    /**
     * Navigates to the series path at {@code series/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the series path scoped to the resulting URL
     */
    public SeriesPath series(String id) { return new SeriesPath(RetrofitUtil.appendPath(retrofit, "series/" + id + "/")); }
    /**
     * Navigates to the plan notes path at {@code notes/} relative to this path.
     *
     * @return the plan notes path scoped to the resulting URL
     */
    public PlanNotesPath notes() {
        return new PlanNotesPath(RetrofitUtil.appendPath(retrofit, "notes/"));
    }

    /**
     * Navigates to the plan times path at {@code plan_times/} relative to this path.
     *
     * @return the plan times path scoped to the resulting URL
     */
    public PlanTimesPath planTimes() {
        return new PlanTimesPath(RetrofitUtil.appendPath(retrofit, "plan_times/"));
    }

    /**
     * Navigates to the plan person path at {@code team_members/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan person path scoped to the resulting URL
     */
    public PlanPersonPath teamMember(String id) { return new PlanPersonPath(RetrofitUtil.appendPath(retrofit, "team_members/" + id + "/")); }
    /**
     * Navigates to the teams path at {@code signup_teams/} relative to this path.
     *
     * @return the teams path scoped to the resulting URL
     */
    public TeamsPath signupTeams() { return new TeamsPath(RetrofitUtil.appendPath(retrofit, "signup_teams/")); }
    /**
     * Navigates to the team path at {@code signup_teams/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the team path scoped to the resulting URL
     */
    public TeamPath signupTeam(String id) { return new TeamPath(RetrofitUtil.appendPath(retrofit, "signup_teams/" + id + "/")); }
    /**
     * Navigates to the team members path at {@code team_members/} relative to this path.
     *
     * @return the team members path scoped to the resulting URL
     */
    public TeamMembersPath teamMembers() {
        return new TeamMembersPath(RetrofitUtil.appendPath(retrofit, "team_members/"));
    }

    /**
     * Navigates to the attachments path at {@code all_attachments/} relative to this path.
     *
     * @return the attachments path scoped to the resulting URL
     */
    public AttachmentsPath allAttachments() { return new AttachmentsPath(RetrofitUtil.appendPath(retrofit, "all_attachments/")); }
    /**
     * Navigates to the attachments path at {@code attachments/} relative to this path.
     *
     * @return the attachments path scoped to the resulting URL
     */
    public AttachmentsPath attachments() {
        return new AttachmentsPath(RetrofitUtil.appendPath(retrofit, "attachments/"));
    }

    /**
     * Navigates to the attachment path at {@code attachments/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the attachment path scoped to the resulting URL
     */
    public AttachmentPath attachment(String id) {
        return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "attachments/" + id + "/"));
    }

    /**
     * Navigates to the items path at {@code items/} relative to this path.
     *
     * @return the items path scoped to the resulting URL
     */
    public ItemsPath items() {
        return new ItemsPath(RetrofitUtil.appendPath(retrofit, "items/"));
    }


    /**
     * Navigates to the item path at {@code items/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the item path scoped to the resulting URL
     */
    public ItemPath item(String id) {
        return new ItemPath(RetrofitUtil.appendPath(retrofit, "items/" + id + "/"));
    }

    /**
     * Navigates to the needed positions path at {@code needed_positions/} relative to this path.
     *
     * @return the needed positions path scoped to the resulting URL
     */
    public NeededPositionsPath neededPositions() { return new NeededPositionsPath(RetrofitUtil.appendPath(retrofit, "needed_positions/")); }
    /**
     * Navigates to the needed position path at {@code needed_positions/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the needed position path scoped to the resulting URL
     */
    public NeededPositionPath neededPosition(String id) { return new NeededPositionPath(RetrofitUtil.appendPath(retrofit, "needed_positions/" + id + "/")); }
    /**
     * Navigates to the series path at {@code series/} relative to this path.
     *
     * @return the series path scoped to the resulting URL
     */
    public SeriesPath series() { return new SeriesPath(RetrofitUtil.appendPath(retrofit, "series/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link PlanService} interface for this path
     */
    public PlanService api() {
        return retrofit.create(PlanService.class);
    }
}
