package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** Options controlling what a public plan displays. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("PublicView")
public class PublicView extends BaseModel {
    private Boolean amazon;
    private Boolean headers;
    @JsonProperty("item_descriptions") private Boolean itemDescriptions;
    @JsonProperty("item_lengths") private Boolean itemLengths;
    private Boolean itunes;
    @JsonProperty("media_items") private Boolean mediaItems;
    @JsonProperty("regular_items") private Boolean regularItems;
    @JsonProperty("series_and_plan_titles") private Boolean seriesAndPlanTitles;
    @JsonProperty("series_artwork") private Boolean seriesArtwork;
    @JsonProperty("service_times") private Boolean serviceTimes;
    @JsonProperty("song_items") private Boolean songItems;
    private Boolean spotify;
    private Boolean vimeo;
    private Boolean youtube;
}
