package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.retrofit.JSONAPIConverterFactory;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.*;
import org.quelea.planningcenter.service.services.*;
import retrofit2.Retrofit;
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
        Retrofit retrofit = new Retrofit.Builder().baseUrl("https://example.com/services/v2/")
            .addConverterFactory(new JSONAPIConverterFactory(new ObjectMapper().registerModule(new JavaTimeModule()), Song.class, Plan.class)).build();
        String songs = retrofit.create(SongsService.class).get(Collections.singletonMap("offset", "25")).request().url().toString();
        assertTrue(songs.contains("offset=25"));
        String plans = retrofit.create(PlansService.class).get(Collections.singletonMap("offset", "25")).request().url().toString();
        assertTrue(plans.contains("offset=25"));
        assertTrue(plans.contains("include=contributors"));
    }
}
