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
 * A musical arrangement of a Services song, including its chart and related keys.
 *
 * <p>The sequence properties describe sections in performance order; the
 * chord chart can contain lyrics and chords. Archived arrangements are exposed
 * through unscoped arrangement paths. See the arrangement service for the
 * documented ambiguity around its restoration action.</p>
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/arrangement">Services Arrangement reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Arrangement")
public class Arrangement extends BaseModel implements Attachable {

    /** Creates an empty Arrangement instance. */
    public Arrangement() { }

    /** Tempo in beats per minute.
     * @return the current value
     * @param bpm the value to set
     */
    private double bpm;
    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at")
    private Instant createdAt;
    /** International Standard Recording Code for the arrangement.
     * @return the current value
     * @param isrc the value to set
     */
    private String isrc;
    /** Alias for the RehearsalMix identifier.
     * @return the current value
     * @param mtid the value to set
     */
    private String mtid;
    /** The RehearsalMix identifier.
     * @return the current value
     * @param rehearsalMixId the value to set
     */
    @JsonProperty("rehearsal_mix_id") private String rehearsalMixId;
    /** The RehearsalMix thumbnail.
     * @return the current value
     * @param rehearsalMixThumbnail the value to set
     */
    @JsonProperty("rehearsal_mix_thumbnail") private String rehearsalMixThumbnail;
    /** Whether chords are present.
     * @return the current value
     * @param hasChords the value to set
     */
    @JsonProperty("has_chords")
    private boolean hasChords;
    /** The length reported by the API.
     * @return the current value
     * @param length the value to set
     */
    private int length;
    /** Musical meter, represented as a string such as {@code 4/4}.
     * @return the current value
     * @param meter the value to set
     */
    private String meter;
    /** Display name of the arrangement.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** Notes associated with the resource.
     * @return the current value
     * @param notes the value to set
     */
    private String notes;
    /** The configured print margin.
     * @return the current value
     * @param printMargin the value to set
     */
    @JsonProperty("print_margin")
    private String printMargin;
    /** The configured print orientation: {@code Portrait} or {@code Landscape}.
     * @return the current value
     * @param printOrientation the value to set
     */
    @JsonProperty("print_orientation")
    private String printOrientation;
    /**
     * The configured print page size. The documented values are
     * {@code Widescreen (16x9)}, {@code Fullscreen (4x3)}, {@code A4},
     * {@code Letter}, {@code Legal}, and {@code 11x17}.
     * @return the current value
     * @param printPageSize the value to set
     */
    @JsonProperty("print_page_size")
    private String printPageSize;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at")
    private Instant updatedAt;
    /** Lyrics and chords in the standard or ChordPro format.
     * @return the current value
     * @param chordChart the value to set
     */
    @JsonProperty("chord_chart")
    private String chordChart;
    /** The font used for the chord chart.
     * @return the current value
     * @param chordChartFont the value to set
     */
    @JsonProperty("chord_chart_font")
    private String chordChartFont;
    /** The chord chart key.
     * @return the current value
     * @param chordChartKey the value to set
     */
    @JsonProperty("chord_chart_key")
    private String chordChartKey;
    /** The number of chord chart columns.
     * @return the current value
     * @param chordChartColumns the value to set
     */
    @JsonProperty("chord_chart_columns")
    private int chordChartColumns;
    /**
     * The chord chart font size. The documented values are 10 through 16,
     * then 18, 20, 22, 24, 26, 28, 32, 36, 42 and 48.
     * @return the current value
     * @param chordChartFontSize the value to set
     */
    @JsonProperty("chord_chart_font_size")
    private int chordChartFontSize;
    /** Whether a chord chart is present.
     * @return the current value
     * @param hasChordChart the value to set
     */
    @JsonProperty("has_chord_chart")
    private boolean hasChordChart;
    /** Whether lyrics are enabled.
     * @return the current value
     * @param lyricsEnabled the value to set
     */
    @JsonProperty("lyrics_enabled")
    private boolean lyricsEnabled;
    /** Whether the number chart is enabled.
     * @return the current value
     * @param numberChartEnabled the value to set
     */
    @JsonProperty("number_chart_enabled")
    private boolean numberChartEnabled;
    /** Whether the numeral chart is enabled.
     * @return the current value
     * @param numeralChartEnabled the value to set
     */
    @JsonProperty("numeral_chart_enabled")
    private boolean numeralChartEnabled;
    /** Labels and numbers describing arrangement sections in order.
     * @return the current value
     * @param sequence the value to set
     */
    private List<String> sequence;
    /** The abbreviated sequence of arrangement sections.
     * @return the current value
     * @param sequenceShort the value to set
     */
    @JsonProperty("sequence_short")
    private List<String> sequenceShort;
    /** The detailed sequence of arrangement sections.
     * @return the current value
     * @param sequenceFull the value to set
     */
    @JsonProperty("sequence_full")
    private List<Section> sequenceFull;
    /** The chord color configured for the chord chart.
     * @return the current value
     * @param chordChartChordColor the value to set
     */
    @JsonProperty("chord_chart_chord_color")
    private int chordChartChordColor;
    /** Time the arrangement was archived, if applicable.
     * @return the current value
     * @param archivedAt the value to set
     */
    @JsonProperty("archived_at")
    private Instant archivedAt;
    /** Lyrics associated with the arrangement.
     * @return the current value
     * @param lyrics the value to set
     */
    private String lyrics;

    /** Person who last updated the arrangement, when supplied in the response.
     * @return the current value
     * @param updatedBy the value to set
     */
    @Relationship("updated_by")
    private Person updatedBy;
    /** Person who created the arrangement, when supplied in the response.
     * @return the current value
     * @param createdBy the value to set
     */
    @Relationship("created_by")
    private Person createdBy;
    /** Song to which the arrangement belongs, when supplied in the response.
     * @return the current value
     * @param song the value to set
     */
    @Relationship("song")
    private Song song;


}
