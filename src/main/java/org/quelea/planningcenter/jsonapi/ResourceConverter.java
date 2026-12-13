package org.quelea.planningcenter.jsonapi;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.quelea.planningcenter.jsonapi.annotations.Id;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;

/**
 * Converts JSON:API response documents to registered model types using Jackson.
 *
 * <p>Included resources are matched by type and ID to relationship linkage.
 * Linkage without included attributes still produces a model containing its ID.
 * Each read uses its own identity map, so repeated references to a resource share
 * the same object and cyclic relationships do not recurse indefinitely.</p>
 *
 * <p>Different Planning Center applications use overlapping type names; create
 * a separate converter for each application. The original JSON document remains
 * available on the returned document for relationship-level links and metadata.</p>
 */
public final class ResourceConverter {
    private final ObjectMapper mapper;
    private final Map<String, Class<?>> registered;

    /**
     * Creates a converter with a separate copy of the supplied mapper.
     * Configure modules such as Jackson's Java time module before passing it.
     * Unrecognized attributes are ignored for forward compatibility.
     * @param mapper Jackson mapper used to read model attributes
     * @param types model classes, annotated with their JSON:API type
     * @throws IllegalArgumentException when a type name is registered twice
     */
    public ResourceConverter(ObjectMapper mapper, Class<?>... types) {
        this.mapper = Objects.requireNonNull(mapper, "mapper").copy()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        Map<String, Class<?>> registry = new HashMap<>();
        for (Class<?> type : Objects.requireNonNull(types, "types")) {
            Objects.requireNonNull(type, "type");
            Type annotation = type.getAnnotation(Type.class);
            if (annotation == null) throw new IllegalArgumentException("Missing JSON:API type on " + type.getName());
            Class<?> previous = registry.putIfAbsent(annotation.value(), type);
            if (previous != null && previous != type) {
                throw new IllegalArgumentException("Duplicate JSON:API type: " + annotation.value());
            }
        }
        registered = Collections.unmodifiableMap(registry);
    }

    /**
     * Reads a single-resource document.
     * @param <T> resource type
     * @param bytes UTF-8 JSON document
     * @param dataType expected resource class
     * @return parsed JSON:API document
     * @throws UncheckedIOException if JSON cannot be parsed or a model cannot be decoded
     * @throws IllegalArgumentException if the document or resource shape is invalid
     */
    public <T> JSONAPIDocument<T> readDocument(byte[] bytes, Class<T> dataType) {
        return readDocument(bytes, (java.lang.reflect.Type) dataType);
    }

    /**
     * Reads a single-resource or collection document using its Java data type.
     * Collection types must be parameterized as {@code List<Resource>}.
     * @param <T> resource or resource-list type
     * @param bytes UTF-8 JSON document
     * @param dataType expected class or parameterized list type
     * @return parsed JSON:API document
     * @throws UncheckedIOException if JSON cannot be parsed or a model cannot be decoded
     * @throws IllegalArgumentException if the document or resource shape is invalid
     */
    @SuppressWarnings("unchecked")
    public <T> JSONAPIDocument<T> readDocument(byte[] bytes, java.lang.reflect.Type dataType) {
        Objects.requireNonNull(bytes, "bytes");
        Objects.requireNonNull(dataType, "dataType");
        try {
            JsonNode root = mapper.readTree(bytes);
            if (root == null || !root.isObject()) throw new IllegalArgumentException("JSON:API document must be an object");
            Context context = new Context();
            JsonNode data = root.get("data");
            if (data != null && data.isArray()) data.forEach(context::index);
            else context.index(data);
            JsonNode included = root.get("included");
            if (included != null && !included.isNull()) {
                if (!included.isArray()) throw new IllegalArgumentException("JSON:API included must be an array");
                included.forEach(context::index);
            }
            Object result = null;
            if (data != null && !data.isNull()) {
                if (dataType instanceof ParameterizedType parameterized
                        && parameterized.getRawType() instanceof Class<?> raw
                        && List.class.isAssignableFrom(raw)) {
                    if (!data.isArray()) throw new IllegalArgumentException("Expected JSON:API collection data");
                    java.lang.reflect.Type elementType = parameterized.getActualTypeArguments()[0];
                    if (!(elementType instanceof Class<?> elementClass)) {
                        throw new IllegalArgumentException("Collection resource type must be a class");
                    }
                    List<Object> items = new ArrayList<>();
                    for (JsonNode item : data) items.add(context.readResource(item, elementClass));
                    result = items;
                } else if (dataType instanceof Class<?> clazz) {
                    if (!data.isObject()) throw new IllegalArgumentException("Expected a JSON:API resource object");
                    result = context.readResource(data, clazz);
                } else {
                    throw new IllegalArgumentException("Unsupported JSON:API data type: " + dataType);
                }
            }
            return new JSONAPIDocument<>((T) result, readLinks(root.get("links")),
                    optional(root, "meta"), optional(root, "errors"), optional(root, "jsonapi"), root);
        } catch (IOException ex) {
            throw new UncheckedIOException("Unable to decode JSON:API response", ex);
        }
    }

    /**
     * Reads a collection document with a known resource class.
     * @param <T> collection resource type
     * @param bytes UTF-8 JSON document
     * @param elementType expected resource class
     * @return parsed JSON:API document containing a list
     * @throws UncheckedIOException if JSON cannot be parsed or a model cannot be decoded
     * @throws IllegalArgumentException if the document or resource shape is invalid
     */
    public <T> JSONAPIDocument<List<T>> readCollectionDocument(byte[] bytes, Class<T> elementType) {
        Objects.requireNonNull(elementType, "elementType");
        return readDocument(bytes, new ParameterizedType() {
            @Override public java.lang.reflect.Type[] getActualTypeArguments() { return new java.lang.reflect.Type[]{elementType}; }
            @Override public java.lang.reflect.Type getRawType() { return List.class; }
            @Override public java.lang.reflect.Type getOwnerType() { return null; }
        });
    }

    private static JsonNode optional(JsonNode node, String name) {
        JsonNode value = node.get(name);
        return value == null || value.isNull() ? null : value;
    }

    private static Links readLinks(JsonNode links) {
        if (links == null || links.isNull()) return null;
        if (!links.isObject()) throw new IllegalArgumentException("JSON:API links must be an object");
        Map<String, Link> result = new LinkedHashMap<>();
        links.properties().forEach(entry -> {
            JsonNode value = entry.getValue();
            if (value.isNull()) return;
            if (value.isTextual()) result.put(entry.getKey(), new Link(value.textValue(), null));
            else if (value.isObject()) {
                JsonNode href = value.get("href");
                result.put(entry.getKey(), new Link(href == null || href.isNull() ? null : href.asText(), optional(value, "meta")));
            } else throw new IllegalArgumentException("Invalid JSON:API link: " + entry.getKey());
        });
        return new Links(result);
    }

    private final class Context {
        private final Map<String, JsonNode> nodes = new HashMap<>();
        private final Map<String, Object> objects = new HashMap<>();

        private void index(JsonNode resource) {
            if (resource == null || resource.isNull()) return;
            if (!resource.isObject()) throw new IllegalArgumentException("JSON:API resource must be an object");
            String key = key(resource);
            if (key != null) nodes.putIfAbsent(key, resource);
        }

        private String key(JsonNode resource) {
            JsonNode type = resource.get("type"), id = resource.get("id");
            return type == null || !type.isTextual() || id == null || id.isNull()
                    ? null : type.textValue() + '\u0000' + id.asText();
        }

        private Object readResource(JsonNode reference, Class<?> expected) throws IOException {
            if (!reference.isObject()) throw new IllegalArgumentException("JSON:API resource must be an object");
            JsonNode typeNode = reference.get("type");
            if (typeNode == null || !typeNode.isTextual()) throw new IllegalArgumentException("JSON:API resource has no type");
            String type = typeNode.textValue();
            Class<?> actual = registered.get(type);
            if (actual == null && !expected.isInterface() && !Modifier.isAbstract(expected.getModifiers())) {
                Type expectedType = expected.getAnnotation(Type.class);
                if (expectedType != null && expectedType.value().equals(type)) actual = expected;
            }
            if (actual == null || !expected.isAssignableFrom(actual)) {
                throw new IllegalArgumentException("Unregistered or incompatible JSON:API resource type: " + type);
            }
            String key = key(reference);
            Object prior = key == null ? null : objects.get(key);
            if (prior != null) return prior;
            JsonNode resource = key == null ? reference : nodes.getOrDefault(key, reference);
            JsonNode attributes = resource.get("attributes");
            if (attributes != null && !attributes.isNull() && !attributes.isObject()) {
                throw new IllegalArgumentException("JSON:API attributes must be an object");
            }
            Object instance = mapper.treeToValue(attributes == null || attributes.isNull()
                    ? mapper.createObjectNode() : attributes, actual);
            if (key != null) objects.put(key, instance);
            JsonNode id = resource.get("id");
            for (Field field : allFields(actual)) {
                if (field.isAnnotationPresent(Id.class) && id != null && !id.isNull()) set(field, instance, id.asText());
            }
            JsonNode relationships = resource.get("relationships");
            if (relationships != null && !relationships.isNull()) {
                if (!relationships.isObject()) throw new IllegalArgumentException("JSON:API relationships must be an object");
                for (Field field : allFields(actual)) {
                    Relationship annotation = field.getAnnotation(Relationship.class);
                    if (annotation == null) continue;
                    JsonNode relation = relationships.get(annotation.value());
                    if (relation == null || relation.isNull()) continue;
                    if (!relation.isObject()) throw new IllegalArgumentException("JSON:API relationship must be an object");
                    JsonNode relatedData = relation.get("data");
                    if (relatedData == null) continue;
                    if (relatedData.isNull()) { set(field, instance, null); continue; }
                    if (List.class.isAssignableFrom(field.getType())) {
                        if (!relatedData.isArray()) throw new IllegalArgumentException("Expected relationship array: " + annotation.value());
                        java.lang.reflect.Type generic = field.getGenericType();
                        if (!(generic instanceof ParameterizedType p) || !(p.getActualTypeArguments()[0] instanceof Class<?> element)) {
                            throw new IllegalArgumentException("Relationship list element type is not a class: " + field);
                        }
                        List<Object> values = new ArrayList<>();
                        for (JsonNode item : relatedData) values.add(readResource(item, element));
                        set(field, instance, values);
                    } else {
                        if (!relatedData.isObject()) throw new IllegalArgumentException("Expected relationship object: " + annotation.value());
                        set(field, instance, readResource(relatedData, field.getType()));
                    }
                }
            }
            return instance;
        }
    }

    private static List<Field> allFields(Class<?> type) {
        List<Field> fields = new ArrayList<>();
        for (Class<?> current = type; current != null && current != Object.class; current = current.getSuperclass()) {
            Collections.addAll(fields, current.getDeclaredFields());
        }
        return fields;
    }

    private static void set(Field field, Object instance, Object value) {
        try {
            field.setAccessible(true);
            field.set(instance, value);
        } catch (IllegalAccessException | IllegalArgumentException ex) {
            throw new IllegalArgumentException("Cannot set JSON:API field " + field, ex);
        }
    }
}
