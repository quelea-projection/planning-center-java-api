package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PersonService;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;
@AllArgsConstructor
public class PersonPath {
    private final Retrofit retrofit;
    public TagPath tag(String id) { return new TagPath(RetrofitUtil.appendPath(retrofit, "tags/" + id + "/")); }
    public TagsPath tags() { return new TagsPath(RetrofitUtil.appendPath(retrofit, "tags/")); }
    public PersonTeamPositionAssignmentsPath positionAssignments() { return new PersonTeamPositionAssignmentsPath(RetrofitUtil.appendPath(retrofit, "person_team_position_assignments/")); }
    public AvailableSignupsPath availableSignups() { return new AvailableSignupsPath(RetrofitUtil.appendPath(retrofit, "available_signups/")); }
    public AvailableSignupPath availableSignup(String id) { return new AvailableSignupPath(RetrofitUtil.appendPath(retrofit, "available_signups/" + id + "/")); }
    public BlockoutsPath blockouts() { return new BlockoutsPath(RetrofitUtil.appendPath(retrofit, "blockouts/")); }
    public BlockoutPath blockout(String id) { return new BlockoutPath(RetrofitUtil.appendPath(retrofit, "blockouts/" + id + "/")); }
    public TextSettingsPath textSettings() { return new TextSettingsPath(RetrofitUtil.appendPath(retrofit, "text_settings/")); }
    public TextSettingPath textSetting(String id) { return new TextSettingPath(RetrofitUtil.appendPath(retrofit, "text_settings/" + id + "/")); }
    public TeamLeadersPath teamLeaders() { return new TeamLeadersPath(RetrofitUtil.appendPath(retrofit, "team_leaders/")); }
    public TeamLeaderPath teamLeader(String id) { return new TeamLeaderPath(RetrofitUtil.appendPath(retrofit, "team_leaders/" + id + "/")); }
    public SchedulingPreferencesPath schedulingPreferences() { return new SchedulingPreferencesPath(RetrofitUtil.appendPath(retrofit, "scheduling_preferences/")); }
    public SchedulingPreferencePath schedulingPreference(String id) { return new SchedulingPreferencePath(RetrofitUtil.appendPath(retrofit, "scheduling_preferences/" + id + "/")); }
    public PlanPeoplePath planPeople() { return new PlanPeoplePath(RetrofitUtil.appendPath(retrofit, "plan_people/")); }
    public PlanPersonPath planPerson(String id) { return new PlanPersonPath(RetrofitUtil.appendPath(retrofit, "plan_people/" + id + "/")); }
    public EmailsPath emails() { return new EmailsPath(RetrofitUtil.appendPath(retrofit, "emails/")); }
    public EmailPath email(String id) { return new EmailPath(RetrofitUtil.appendPath(retrofit, "emails/" + id + "/")); }
    public SchedulesPath schedules() { return new SchedulesPath(RetrofitUtil.appendPath(retrofit, "schedules/")); }
    public SchedulePath schedule(String id) { return new SchedulePath(RetrofitUtil.appendPath(retrofit, "schedules/" + id + "/")); }
    public PersonService api() { return retrofit.create(PersonService.class); }
}
