package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.AccessLevel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;
import java.util.List;

/**
 * A scheduled Services plan, its summary attributes and related resources.
 *
 * <p>The date strings are display values, while {@link #getSortDate()} and
 * the other timestamp properties are instants. Use the Services collection
 * and individual-plan paths to retrieve plans and their related resources.
 * For example, a {@code plan_times} include can populate {@link #getPlanTimes()};
 * a null list does not establish that a plan has no times.</p>
 *
 * <p>This response model also exposes setters, but an attribute being present
 * here does not make it writable. Use the appropriate operation and its
 * documented assignable attributes when building a request body.</p>
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/plan">Services Plan reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Plan")
public class Plan extends BaseModel implements Attachable {

    /** Creates an empty Plan instance. */
    public Plan() { }

    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at")
    private Instant createdAt;
    /** Title displayed for the plan.
     * @return the current value
     * @param title the value to set
     */
    private String title;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at")
    private Instant updatedAt;
    @JsonProperty("public")
    @Getter(value = AccessLevel.NONE)
    @Setter(value = AccessLevel.NONE)
    private boolean public_;

    /**
     * Returns the plan's {@code public} attribute.
     *
     * @return whether the plan is public; {@code false} is also the Java default
     *         when this primitive attribute is omitted from a response
     */
    public boolean isPublic() {
        return public_;
    }

    /**
     * Sets the plan's {@code public} attribute.
     *
     * @param p whether the plan is public
     */
    public void setPublic(boolean p) {
        this.public_ = p;
    }

    /** Title of the associated series, including series without artwork.
     * @return the current value
     * @param seriesTitle the value to set
     */
    @JsonProperty("series_title")
    private String seriesTitle;
    /** The number of plan notes.
     * @return the current value
     * @param planNotesCount the value to set
     */
    @JsonProperty("plan_notes_count")
    private int planNotesCount;
    /** The number of other plan times.
     * @return the current value
     * @param otherTimeCount the value to set
     */
    @JsonProperty("other_time_count")
    private int otherTimeCount;
    /** The number of rehearsal times.
     * @return the current value
     * @param rehearsalTimeCount the value to set
     */
    @JsonProperty("rehearsal_time_count")
    private int rehearsalTimeCount;
    /** The number of service times.
     * @return the current value
     * @param serviceTimeCount the value to set
     */
    @JsonProperty("service_time_count")
    private int serviceTimeCount;
    /** The number of people scheduled on the plan.
     * @return the current value
     * @param planPeopleCount the value to set
     */
    @JsonProperty("plan_people_count")
    private int planPeopleCount;
    /** The number of needed positions.
     * @return the current value
     * @param neededPositionsCount the value to set
     */
    @JsonProperty("needed_positions_count")
    private int neededPositionsCount;
    /** Number of items visible to the current user, including songs, media and headers.
     * @return the current value
     * @param itemsCount the value to set
     */
    @JsonProperty("items_count")
    private int itemsCount;
    /** Total length of items excluding those before and after the service.
     * @return the current value
     * @param totalLength the value to set
     */
    @JsonProperty("total_length")
    private int totalLength;
    /** Whether the plan spans multiple days.
     * @return the current value
     * @param multiDay the value to set
     */
    @JsonProperty("multi_day")
    private boolean multiDay;
    /** File expiration time, 15 days after the last service time.
     * @return the current value
     * @param filesExpireAt the value to set
     */
    @JsonProperty("files_expire_at")
    private Instant filesExpireAt;
    /**
     * Time used to order plans chronologically. Services chooses the first
     * service time; if there is none, it falls back to rehearsal times, other
     * times, then the current time.
     * @return the current value
     * @param sortDate the value to set
     */
    @JsonProperty("sort_date")
    private Instant sortDate;
    /** The last time associated with the plan.
     * @return the current value
     * @param lastTimeAt the value to set
     */
    @JsonProperty("last_time_at")
    private Instant lastTimeAt;
    /** Whether the current user can view the order.
     * @return the current value
     * @param canViewOrder the value to set
     */
    @JsonProperty("can_view_order") private Boolean canViewOrder;
    /** The URL of this resource in Planning Center.
     * @return the current value
     * @param planningCenterUrl the value to set
     */
    @JsonProperty("planning_center_url") private String planningCenterUrl;
    /** Whether order view is preferred.
     * @return the current value
     * @param prefersOrderView the value to set
     */
    @JsonProperty("prefers_order_view") private Boolean prefersOrderView;
    /**
     * Whether scheduled publishing currently makes the plan public: the service
     * type has scheduled publishing enabled and the service date has arrived
     * in the organization's time zone.
     * @return the current value
     * @param publicBySchedule the value to set
     */
    @JsonProperty("public_by_schedule") private Boolean publicBySchedule;
    /** Whether the resource is rehearsable.
     * @return the current value
     * @param rehearsable the value to set
     */
    private Boolean rehearsable;
    /** Current user's permissions for the plan's service type.
     * @return the current value
     * @param permissions the value to set
     */
    private String permissions;
    /** Full date string representing the plan's service times.
     * @return the current value
     * @param dates the value to set
     */
    private String dates;
    /** Abbreviated service-time dates without the year.
     * @return the current value
     * @param shortDates the value to set
     */
    @JsonProperty("short_dates")
    private String shortDates;
    /** Whether reminders are disabled.
     * @return the current value
     * @param remindersDisabled the value to set
     */
    @JsonProperty("reminders_disabled")
    private boolean remindersDisabled;


    /** Contributors associated with the plan, when supplied in the response.
     * @return the current value
     * @param contributors the value to set
     */
    @Relationship("contributors")
    private List<Contributor> contributors;
    /** The authenticated person's schedules for the plan, when supplied in the response.
     * @return the current value
     * @param mySchedules the value to set
     */
    @Relationship("my_schedules")
    private List<Schedule> mySchedules;
    /** Times associated with the plan, when supplied in the response.
     * @return the current value
     * @param planTimes the value to set
     */
    @Relationship("plan_times")
    private List<PlanTime> planTimes;

    /** Service type containing the plan, when supplied in the response.
     * @return the current value
     * @param serviceType the value to set
     */
    @Relationship("service_type")
    private ServiceType serviceType;
    /** Next plan associated with this plan, when supplied in the response.
     * @return the current value
     * @param nextPlan the value to set
     */
    @Relationship("next_plan")
    private Plan nextPlan;
    /** Previous plan associated with this plan, when supplied in the response.
     * @return the current value
     * @param previousPlan the value to set
     */
    @Relationship("previous_plan")
    private Plan previousPlan;
    /** Attachment types associated with this plan, when supplied in the response.
     * @return the current value
     * @param attachmentTypes the value to set
     */
    @Relationship("attachment_types")
    private List<AttachmentType> attachmentTypes;
    /** Identifier of the linked Publishing episode, when supplied in the response.
     * @return the current value
     * @param linkedPublishingEpisode the value to set
     */
    @Relationship("linked_publishing_episode")
    private LinkedPublishingEpisode linkedPublishingEpisode;

    /** Series associated with the plan, when supplied in the response.
     * @return the current value
     * @param series the value to set
     */
    @Relationship("series")
    private Series series;
    /** Person who created the plan, when supplied in the response.
     * @return the current value
     * @param createdBy the value to set
     */
    @Relationship("created_by")
    private Person createdBy;
    /** Person who last updated the plan, when supplied in the response.
     * @return the current value
     * @param updatedBy the value to set
     */
    @Relationship("updated_by")
    private Person updatedBy;
}
