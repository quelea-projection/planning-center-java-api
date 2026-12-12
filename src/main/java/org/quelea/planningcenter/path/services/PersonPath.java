package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.PersonService;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;
/**
 * Navigation and service access for a person in Services.
 *
 * <p>Use {@link OrganizationPath#me()} for the person associated with the
 * current credentials, or {@link OrganizationPath#person(String)} for a
 * Services person ID. This is the Services person resource, distinct from
 * a person in the separate People API. Its related paths include blockouts,
 * available signups and position assignments. Navigation does not itself
 * send a request.</p>
 */
public class PersonPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public PersonPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Navigates to the tag path at {@code tags/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the tag path scoped to the resulting URL
     */
    public TagPath tag(String id) { return new TagPath(RetrofitUtil.appendPath(retrofit, "tags/" + id + "/")); }
    /**
     * Navigates to the tags path at {@code tags/} relative to this path.
     *
     * @return the tags path scoped to the resulting URL
     */
    public TagsPath tags() { return new TagsPath(RetrofitUtil.appendPath(retrofit, "tags/")); }
    /**
     * Navigates to the person team position assignments path at {@code person_team_position_assignments/} relative to this path.
     *
     * @return the person team position assignments path scoped to the resulting URL
     */
    public PersonTeamPositionAssignmentsPath positionAssignments() { return new PersonTeamPositionAssignmentsPath(RetrofitUtil.appendPath(retrofit, "person_team_position_assignments/")); }
    /**
     * Navigates to the available signups path at {@code available_signups/} relative to this path.
     *
     * @return the available signups path scoped to the resulting URL
     */
    public AvailableSignupsPath availableSignups() { return new AvailableSignupsPath(RetrofitUtil.appendPath(retrofit, "available_signups/")); }
    /**
     * Navigates to the available signup path at {@code available_signups/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the available signup path scoped to the resulting URL
     */
    public AvailableSignupPath availableSignup(String id) { return new AvailableSignupPath(RetrofitUtil.appendPath(retrofit, "available_signups/" + id + "/")); }
    /**
     * Navigates to the blockouts path at {@code blockouts/} relative to this path.
     *
     * @return the blockouts path scoped to the resulting URL
     */
    public BlockoutsPath blockouts() { return new BlockoutsPath(RetrofitUtil.appendPath(retrofit, "blockouts/")); }
    /**
     * Navigates to the blockout path at {@code blockouts/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the blockout path scoped to the resulting URL
     */
    public BlockoutPath blockout(String id) { return new BlockoutPath(RetrofitUtil.appendPath(retrofit, "blockouts/" + id + "/")); }
    /**
     * Navigates to the text settings path at {@code text_settings/} relative to this path.
     *
     * @return the text settings path scoped to the resulting URL
     */
    public TextSettingsPath textSettings() { return new TextSettingsPath(RetrofitUtil.appendPath(retrofit, "text_settings/")); }
    /**
     * Navigates to the text setting path at {@code text_settings/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the text setting path scoped to the resulting URL
     */
    public TextSettingPath textSetting(String id) { return new TextSettingPath(RetrofitUtil.appendPath(retrofit, "text_settings/" + id + "/")); }
    /**
     * Navigates to the team leaders path at {@code team_leaders/} relative to this path.
     *
     * @return the team leaders path scoped to the resulting URL
     */
    public TeamLeadersPath teamLeaders() { return new TeamLeadersPath(RetrofitUtil.appendPath(retrofit, "team_leaders/")); }
    /**
     * Navigates to the team leader path at {@code team_leaders/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the team leader path scoped to the resulting URL
     */
    public TeamLeaderPath teamLeader(String id) { return new TeamLeaderPath(RetrofitUtil.appendPath(retrofit, "team_leaders/" + id + "/")); }
    /**
     * Navigates to the scheduling preferences path at {@code scheduling_preferences/} relative to this path.
     *
     * @return the scheduling preferences path scoped to the resulting URL
     */
    public SchedulingPreferencesPath schedulingPreferences() { return new SchedulingPreferencesPath(RetrofitUtil.appendPath(retrofit, "scheduling_preferences/")); }
    /**
     * Navigates to the scheduling preference path at {@code scheduling_preferences/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the scheduling preference path scoped to the resulting URL
     */
    public SchedulingPreferencePath schedulingPreference(String id) { return new SchedulingPreferencePath(RetrofitUtil.appendPath(retrofit, "scheduling_preferences/" + id + "/")); }
    /**
     * Navigates to the plan people path at {@code plan_people/} relative to this path.
     *
     * @return the plan people path scoped to the resulting URL
     */
    public PlanPeoplePath planPeople() { return new PlanPeoplePath(RetrofitUtil.appendPath(retrofit, "plan_people/")); }
    /**
     * Navigates to the plan person path at {@code plan_people/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan person path scoped to the resulting URL
     */
    public PlanPersonPath planPerson(String id) { return new PlanPersonPath(RetrofitUtil.appendPath(retrofit, "plan_people/" + id + "/")); }
    /**
     * Navigates to the emails path at {@code emails/} relative to this path.
     *
     * @return the emails path scoped to the resulting URL
     */
    public EmailsPath emails() { return new EmailsPath(RetrofitUtil.appendPath(retrofit, "emails/")); }
    /**
     * Navigates to the email path at {@code emails/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the email path scoped to the resulting URL
     */
    public EmailPath email(String id) { return new EmailPath(RetrofitUtil.appendPath(retrofit, "emails/" + id + "/")); }
    /**
     * Navigates to the schedules path at {@code schedules/} relative to this path.
     *
     * @return the schedules path scoped to the resulting URL
     */
    public SchedulesPath schedules() { return new SchedulesPath(RetrofitUtil.appendPath(retrofit, "schedules/")); }
    /**
     * Navigates to the schedule path at {@code schedules/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the schedule path scoped to the resulting URL
     */
    public SchedulePath schedule(String id) { return new SchedulePath(RetrofitUtil.appendPath(retrofit, "schedules/" + id + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link PersonService} interface for this path
     */
    public PersonService api() { return retrofit.create(PersonService.class); }
}
