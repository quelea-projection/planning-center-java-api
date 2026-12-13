package org.quelea.planningcenter.jsonapi;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.jsonapi.annotations.Id;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import static org.junit.jupiter.api.Assertions.*;

class ResourceConverterTest {
    @Type("Person")
    public static class Person {
        @Id public String id;
        @JsonProperty("display_name") public String name;
        @Relationship("friend") public Person friend;
        @Relationship("assignments") public List<Assignable> assignments;
        @Relationship("team") public Team team;
    }

    interface Assignable { }

    @Type("Position")
    public static class Position implements Assignable {
        @Id public String id;
        public String name;
        @Relationship("person") public Person person;
    }

    @Type("Team")
    public static class Team {
        @Id public String id;
    }

    @SuppressWarnings("unused")
    private List<Person> listType;

    private static byte[] json(String value) { return value.getBytes(StandardCharsets.UTF_8); }

    private static ResourceConverter converter() {
        return new ResourceConverter(new ObjectMapper(), Person.class, Position.class);
    }

    @Test void resolvesLinkageIncludesPolymorphismAndCycles() {
        String input = """
                {"data":{"type":"Person","id":"1","attributes":{"display_name":"Ada"},
                  "relationships":{"friend":{"data":{"type":"Person","id":"2"}},
                    "assignments":{"data":[{"type":"Position","id":"3"}]}}},
                 "included":[{"type":"Person","id":"2","attributes":{"display_name":"Grace"},
                    "relationships":{"friend":{"data":{"type":"Person","id":"1"}}}},
                   {"type":"Position","id":"3","attributes":{"name":"Singer"},
                    "relationships":{"person":{"data":{"type":"Person","id":"1"}}}}]}
                """;
        Person person = converter().readDocument(json(input), Person.class).get();
        assertEquals("1", person.id);
        assertEquals("Ada", person.name);
        assertEquals("Grace", person.friend.name);
        assertSame(person, person.friend.friend);
        Position position = assertInstanceOf(Position.class, person.assignments.get(0));
        assertEquals("3", position.id);
        assertEquals("Singer", position.name);
        assertSame(person, position.person);
    }

    @Test void leavesLinkageWithoutIncludedAttributesAsAnIdOnlyResource() {
        String input = """
                {"data":{"type":"Person","id":"1","attributes":{},
                  "relationships":{"friend":{"data":{"type":"Person","id":"2"}}}}}
                """;
        Person person = converter().readDocument(json(input), Person.class).get();
        assertEquals("2", person.friend.id);
        assertNull(person.friend.name);
    }

    @Test void supportsConcreteRelatedModelsEvenWhenNotExplicitlyRegistered() {
        String input = "{\"data\":{\"type\":\"Person\",\"id\":\"1\",\"relationships\":{\"team\":{\"data\":{\"type\":\"Team\",\"id\":\"8\"}}}}}";
        assertEquals("8", converter().readDocument(json(input), Person.class).get().team.id);
    }

    @Test void readsListDataAndLinkMetadata() throws Exception {
        String input = """
                {"data":[{"type":"Person","id":"1","attributes":{"display_name":"Ada"}}],
                 "meta":{"total_count":1},"links":{"next":{"href":"?offset=1","meta":{"count":1}},"self":"/people"}}
                """;
        java.lang.reflect.Type list = getClass().getDeclaredField("listType").getGenericType();
        JSONAPIDocument<List<Person>> doc = converter().readDocument(json(input), list);
        assertEquals("Ada", doc.get().get(0).name);
        assertEquals(1, doc.getMeta().get("total_count").intValue());
        assertEquals("?offset=1", doc.getLinks().getNext().getHref());
        assertEquals(1, doc.getLinks().getNext().getMeta().get("count").intValue());
        assertEquals("/people", doc.getLinks().get("self").getHref());
        assertTrue(doc.getRaw().get("data").isArray());
        assertEquals("1", converter().readCollectionDocument(json(input), Person.class).get().get(0).id);
    }

    @Test void leavesAbsentAndNullRelationshipsUnsetAndPreservesEmptyCollections() {
        for (String data : new String[]{"{}", "{\"friend\":{\"data\":null}}"}) {
            String input = "{\"data\":{\"type\":\"Person\",\"id\":\"1\",\"relationships\":" + data + "}}";
            assertNull(converter().readDocument(json(input), Person.class).get().friend);
        }
        String input = "{\"data\":{\"type\":\"Person\",\"id\":\"1\",\"relationships\":{\"assignments\":{\"data\":[]}}}}";
        assertTrue(converter().readDocument(json(input), Person.class).get().assignments.isEmpty());
        assertNull(converter().readDocument(json("{\"data\":null}"), Person.class).get());
    }

    @Test void rejectsMalformedAndUnknownPolymorphicResources() {
        assertThrows(IllegalArgumentException.class, () -> converter().readDocument(json("[]"), Person.class));
        assertThrows(IllegalArgumentException.class, () -> converter().readDocument(json("{\"data\":[]}"), Person.class));
        assertThrows(IllegalArgumentException.class, () -> converter().readDocument(json("{\"data\":{\"type\":\"Other\",\"id\":\"1\"}}"), Person.class));
        assertThrows(java.io.UncheckedIOException.class, () -> converter().readDocument(json("{"), Person.class));
        String input = "{\"data\":{\"type\":\"Person\",\"id\":\"1\",\"relationships\":{\"assignments\":{\"data\":[{\"type\":\"Unknown\",\"id\":\"9\"}]}}}}";
        assertThrows(IllegalArgumentException.class, () -> converter().readDocument(json(input), Person.class));
    }

    @Test void retainsLinksOnlyRelationshipsAndUnrecognizedUnlinkedIncludes() {
        String input = """
                {"data":{"type":"Person","id":"1","attributes":null,
                  "relationships":{"friend":{"links":{"related":"/people/2"},"meta":{"available":true}}}},
                 "included":[{"type":"FutureResource","id":"9","attributes":{"name":"Unrecognized"}}]}
                """;
        JSONAPIDocument<Person> result = converter().readDocument(json(input), Person.class);
        assertEquals("1", result.get().id);
        assertNull(result.get().friend);
        assertEquals("/people/2", result.getRaw().at("/data/relationships/friend/links/related").textValue());
        assertTrue(result.getRaw().at("/data/relationships/friend/meta/available").booleanValue());
        assertEquals("FutureResource", result.getRaw().at("/included/0/type").textValue());
    }

    @Test void preservesErrorsWhenPrimaryDataIsAbsent() {
        JSONAPIDocument<Person> result = converter().readDocument(json("{\"errors\":[{\"detail\":\"Not found\"}]}"), Person.class);
        assertNull(result.get());
        assertEquals("Not found", result.getErrors().get(0).get("detail").textValue());
        assertNull(result.getLinks());
        assertNull(result.getMeta());
    }
}
