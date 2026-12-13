package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.PlanService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;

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

    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public PlanPath(ApiClient client) {
        this.client = client;
    }

    /**
     * Navigates to the attendances path at {@code attendances/} relative to this path.
     *
     * @return the attendances path scoped to the resulting URL
     */
    public AttendancesPath attendances() { return new AttendancesPath(ApiClientUtil.appendPath(client, "attendances/")); }
    /**
     * Navigates to the attendance path at {@code attendances/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the attendance path scoped to the resulting URL
     */
    public AttendancePath attendance(String id) { return new AttendancePath(ApiClientUtil.appendPath(client, "attendances/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plan note path at {@code notes/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan note path scoped to the resulting URL
     */
    public PlanNotePath note(String id) { return new PlanNotePath(ApiClientUtil.appendPath(client, "notes/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the next-plan association at {@code next_plan/} relative to this plan.
     *
     * @return a path whose service reads the associated next plan
     */
    public PlanPath nextPlan() { return new PlanPath(ApiClientUtil.appendPath(client, "next_plan/")); }
    /**
     * Navigates to the previous-plan association at {@code previous_plan/} relative to this plan.
     *
     * @return a path whose service reads the associated previous plan
     */
    public PlanPath previousPlan() { return new PlanPath(ApiClientUtil.appendPath(client, "previous_plan/")); }
    /**
     * Navigates to the lives path at {@code live/} relative to this path.
     *
     * @return the lives path scoped to the resulting URL
     */
    public LivesPath live() { return new LivesPath(ApiClientUtil.appendPath(client, "live/")); }
    /**
     * Navigates to the live path at {@code live/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the live path scoped to the resulting URL
     */
    public LivePath live(String id) { return new LivePath(ApiClientUtil.appendPath(client, "live/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the contributors path at {@code contributors/} relative to this path.
     *
     * @return the contributors path scoped to the resulting URL
     */
    public ContributorsPath contributors() { return new ContributorsPath(ApiClientUtil.appendPath(client, "contributors/")); }
    /**
     * Navigates to the contributor path at {@code contributors/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the contributor path scoped to the resulting URL
     */
    public ContributorPath contributor(String id) { return new ContributorPath(ApiClientUtil.appendPath(client, "contributors/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the authenticated person's schedules for this plan at {@code my_schedules/}.
     *
     * @return the current person's schedule collection for this plan
     */
    public SchedulesPath mySchedules() { return new SchedulesPath(ApiClientUtil.appendPath(client, "my_schedules/")); }
    /**
     * Navigates to the plan time path at {@code plan_times/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan time path scoped to the resulting URL
     */
    public PlanTimePath planTime(String id) { return new PlanTimePath(ApiClientUtil.appendPath(client, "plan_times/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plan path at {@code next_plan/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath nextPlan(String id) { return new PlanPath(ApiClientUtil.appendPath(client, "next_plan/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plan path at {@code previous_plan/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath previousPlan(String id) { return new PlanPath(ApiClientUtil.appendPath(client, "previous_plan/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the schedule path at {@code my_schedules/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the schedule path scoped to the resulting URL
     */
    public SchedulePath mySchedule(String id) { return new SchedulePath(ApiClientUtil.appendPath(client, "my_schedules/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the series path at {@code series/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the series path scoped to the resulting URL
     */
    public SeriesPath series(String id) { return new SeriesPath(ApiClientUtil.appendPath(client, "series/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plan notes path at {@code notes/} relative to this path.
     *
     * @return the plan notes path scoped to the resulting URL
     */
    public PlanNotesPath notes() {
        return new PlanNotesPath(ApiClientUtil.appendPath(client, "notes/"));
    }

    /**
     * Navigates to the plan times path at {@code plan_times/} relative to this path.
     *
     * @return the plan times path scoped to the resulting URL
     */
    public PlanTimesPath planTimes() {
        return new PlanTimesPath(ApiClientUtil.appendPath(client, "plan_times/"));
    }

    /**
     * Navigates to the plan person path at {@code team_members/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan person path scoped to the resulting URL
     */
    public PlanPersonPath teamMember(String id) { return new PlanPersonPath(ApiClientUtil.appendPath(client, "team_members/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the teams path at {@code signup_teams/} relative to this path.
     *
     * @return the teams path scoped to the resulting URL
     */
    public TeamsPath signupTeams() { return new TeamsPath(ApiClientUtil.appendPath(client, "signup_teams/")); }
    /**
     * Navigates to the team path at {@code signup_teams/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the team path scoped to the resulting URL
     */
    public TeamPath signupTeam(String id) { return new TeamPath(ApiClientUtil.appendPath(client, "signup_teams/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the team members path at {@code team_members/} relative to this path.
     *
     * @return the team members path scoped to the resulting URL
     */
    public TeamMembersPath teamMembers() {
        return new TeamMembersPath(ApiClientUtil.appendPath(client, "team_members/"));
    }

    /**
     * Navigates to the attachments path at {@code all_attachments/} relative to this path.
     *
     * @return the attachments path scoped to the resulting URL
     */
    public AttachmentsPath allAttachments() { return new AttachmentsPath(ApiClientUtil.appendPath(client, "all_attachments/")); }
    /**
     * Navigates to the attachments path at {@code attachments/} relative to this path.
     *
     * @return the attachments path scoped to the resulting URL
     */
    public AttachmentsPath attachments() {
        return new AttachmentsPath(ApiClientUtil.appendPath(client, "attachments/"));
    }

    /**
     * Navigates to the attachment path at {@code attachments/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the attachment path scoped to the resulting URL
     */
    public AttachmentPath attachment(String id) {
        return new AttachmentPath(ApiClientUtil.appendPath(client, "attachments/" + ApiClientUtil.pathSegment(id) + "/"));
    }

    /**
     * Navigates to the items path at {@code items/} relative to this path.
     *
     * @return the items path scoped to the resulting URL
     */
    public ItemsPath items() {
        return new ItemsPath(ApiClientUtil.appendPath(client, "items/"));
    }


    /**
     * Navigates to the item path at {@code items/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the item path scoped to the resulting URL
     */
    public ItemPath item(String id) {
        return new ItemPath(ApiClientUtil.appendPath(client, "items/" + ApiClientUtil.pathSegment(id) + "/"));
    }

    /**
     * Navigates to the needed positions path at {@code needed_positions/} relative to this path.
     *
     * @return the needed positions path scoped to the resulting URL
     */
    public NeededPositionsPath neededPositions() { return new NeededPositionsPath(ApiClientUtil.appendPath(client, "needed_positions/")); }
    /**
     * Navigates to the needed position path at {@code needed_positions/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the needed position path scoped to the resulting URL
     */
    public NeededPositionPath neededPosition(String id) { return new NeededPositionPath(ApiClientUtil.appendPath(client, "needed_positions/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the series path at {@code series/} relative to this path.
     *
     * @return the series path scoped to the resulting URL
     */
    public SeriesPath series() { return new SeriesPath(ApiClientUtil.appendPath(client, "series/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link PlanService} interface for this path
     */
    public PlanService api() {
        return client.create(PlanService.class);
    }
}
