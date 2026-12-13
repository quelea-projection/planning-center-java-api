package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;
import java.util.List;

/**
 * A person’s scheduled assignment and response information.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/schedule">Services Schedule reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Schedule")
public class Schedule extends BaseModel {

    /** Creates an empty Schedule instance. */
    public Schedule() { }

    /** The date used for sorting.
     * @return the current value
     * @param sortDate the value to set
     */
    @JsonProperty("sort_date")
    private Instant sortDate;
    /** The formatted dates.
     * @return the current value
     * @param dates the value to set
     */
    private String dates;
    /** The reason given for declining.
     * @return the current value
     * @param declineReason the value to set
     */
    @JsonProperty("decline_reason")
    private String declineReason;
    /** The organization’s display name.
     * @return the current value
     * @param organizationName the value to set
     */
    @JsonProperty("organization_name")
    private String organizationName;
    /** The organization’s time zone identifier.
     * @return the current value
     * @param organizationTimeZone the value to set
     */
    @JsonProperty("organization_time_zone")
    private String organizationTimeZone;
    /** The organization’s 24-hour time setting as returned by the API.
     * @return the current value
     * @param organization24HourTime the value to set
     */
    @JsonProperty("organization_twenty_four_hour_time")
    private String organization24HourTime;
    /** The person’s display name.
     * @return the current value
     * @param personName the value to set
     */
    @JsonProperty("person_name")
    private String personName;
    /** The position’s display times.
     * @return the current value
     * @param positionDisplayTimes the value to set
     */
    @JsonProperty("position_display_times")
    private String positionDisplayTimes;
    /** The display name of the person who receives responses.
     * @return the current value
     * @param respondsToName the value to set
     */
    @JsonProperty("responds_to_name")
    private String respondsToName;
    /** The service type’s display name.
     * @return the current value
     * @param serviceTypeName the value to set
     */
    @JsonProperty("service_type_name")
    private String serviceTypeName;
    /** The abbreviated formatted dates.
     * @return the current value
     * @param shortDates the value to set
     */
    @JsonProperty("short_dates")
    private String shortDates;
    /** The status reported by the API.
     * @return the current value
     * @param status the value to set
     */
    @JsonProperty("status")
    private String status;
    /** The team’s display name.
     * @return the current value
     * @param teamName the value to set
     */
    @JsonProperty("team_name")
    private String teamName;
    /** The team position’s display name.
     * @return the current value
     * @param teamPositionName the value to set
     */
    @JsonProperty("team_position_name")
    private String teamPositionName;
    /** Whether a partial acceptance is allowed.
     * @return the current value
     * @param canAcceptPartial the value to set
     */
    @JsonProperty("can_accept_partial")
    private boolean canAcceptPartial;
    /** Whether a one-time partial acceptance is allowed.
     * @return the current value
     * @param canAcceptPartialOneTime the value to set
     */
    @JsonProperty("can_accept_partial_one_time")
    private boolean canAcceptPartialOneTime;
    /** Whether rehearsal is allowed.
     * @return the current value
     * @param canRehearse the value to set
     */
    @JsonProperty("can_rehearse")
    private Boolean canRehearse;
    /** The rescheduling setting for declined assignments.
     * @return the current value
     * @param rescheduleDeclines the value to set
     */
    @JsonProperty("reschedule_declines")
    private String rescheduleDeclines;
    /** Whether the scheduled plan is visible to the scheduled person.
     * @return the current value
     * @param planVisible the value to set
     */
    @JsonProperty("plan_visible")
    private boolean planVisible;
    /** Whether the scheduled plan is visible to the current user.
     * @return the current value
     * @param planVisibleToMe the value to set
     */
    @JsonProperty("plan_visible_to_me")
    private boolean planVisibleToMe;

    /** The related person, when supplied in the response.
     * @return the current value
     * @param person the value to set
     */
    @Relationship("person")
    private Person person;
    /** The related service type, when supplied in the response.
     * @return the current value
     * @param serviceType the value to set
     */
    @Relationship("service_type")
    private ServiceType serviceType;
    /** The related organization, when supplied in the response.
     * @return the current value
     * @param organization the value to set
     */
    @Relationship("organization")
    private Organization organization;
    /** The related person scheduled on the plan, when supplied in the response.
     * @return the current value
     * @param planPerson the value to set
     */
    @Relationship("plan_person")
    private PlanPerson planPerson;
    /** The related plan, when supplied in the response.
     * @return the current value
     * @param plan the value to set
     */
    @Relationship("plan")
    private Plan plan;
    /** The related team, when supplied in the response.
     * @return the current value
     * @param team the value to set
     */
    @Relationship("team")
    private Team team;
    /** The related person who receives scheduling responses, when supplied in the response.
     * @return the current value
     * @param respondsToPerson the value to set
     */
    @Relationship("responds_to_person")
    private Person respondsToPerson;
    /** The {@code times} relationship, when supplied in the response.
     * @return the current value
     * @param times the value to set
     */
    @Relationship("times")
    private List<PlanTime> times;

}
