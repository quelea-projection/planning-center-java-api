package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.*;
import org.quelea.planningcenter.service.services.*;
import org.quelea.planningcenter.http.ApiClient;
import java.time.LocalDate;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

class ContractRegressionTest {
    @Test void personDatesAndPreferenceDayMatchApi() throws Exception {
        ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
        Person person = mapper.readValue("{\"birthdate\":\"2000-01-01\",\"anniversary\":\"2001-02-03\"}", Person.class);
        assertEquals(LocalDate.of(2000, 1, 1), person.getBirthdate());
        assertEquals(LocalDate.of(2001, 2, 3), person.getAnniversary());
        assertEquals(Integer.valueOf(1), mapper.readValue("{\"day_of_week\":1}", TimePreferenceOption.class).getDayOfWeek());
        assertEquals("scheduled_by", PlanPerson.class.getDeclaredField("scheduledBy").getAnnotation(Relationship.class).value());
    }
    @Test void collectionQueriesAllowPaginationAndPlansKeepIncludes() {
        ApiClient retrofit = new ApiClient.Builder().baseUrl("https://example.com/services/v2/")
            .converter(new ResourceConverter(new ObjectMapper().registerModule(new JavaTimeModule()), Song.class, Plan.class)).build();
        String songs = retrofit.create(SongsService.class).get(Collections.singletonMap("offset", "25")).request().url().toString();
        assertTrue(songs.contains("offset=25"));
        String plans = retrofit.create(PlansService.class).get(Collections.singletonMap("offset", "25")).request().url().toString();
        assertTrue(plans.contains("offset=25"));
        assertTrue(plans.contains("include=contributors"));
    }
    @Test void attachmentAndTimestampsFollowWireTypes() throws Exception {
        ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
        Attachment attachment = mapper.readValue("{\"page_order\":\"1,3,2\",\"created_at\":\"2024-02-01T10:00:00Z\"}", Attachment.class);
        assertEquals("1,3,2", attachment.getPageOrder());
        assertEquals(java.time.Instant.parse("2024-02-01T10:00:00Z"), attachment.getCreatedAt());
    }
    @Test void customIncludeReplacesDefault() {
        ApiClient retrofit = new ApiClient.Builder().baseUrl("https://example.com/")
            .converter(new ResourceConverter(new ObjectMapper().registerModule(new JavaTimeModule()), Plan.class)).build();
        org.quelea.planningcenter.http.ApiUrl url = retrofit.create(PlansService.class).get(Collections.singletonMap("include", "series")).request().url();
        assertEquals(Collections.singletonList("series"), url.queryParameterValues("include"));
    }
}
