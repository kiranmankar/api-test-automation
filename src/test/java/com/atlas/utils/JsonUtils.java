
package com.atlas.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public final class JsonUtils {

    private static final ObjectMapper OBJECT_MAPPER =
            new ObjectMapper();

    private JsonUtils() {
        // Prevent object creation
    }

    public static String toJson(Object object) {

        try {
            return OBJECT_MAPPER.writeValueAsString(object);

        } catch (JsonProcessingException exception) {
            throw new IllegalArgumentException(
                    "Unable to serialize object into JSON.",
                    exception);
        }
    }

    public static <T> T fromJson(
            String json, Class<T> targetClass) {

        try {
            return OBJECT_MAPPER.readValue(json, targetClass);

        } catch (JsonProcessingException exception) {
            throw new IllegalArgumentException(
                    "Unable to deserialize JSON into "
                            + targetClass.getSimpleName(),
                    exception);
        }
    }

    public static <T> T fromJson(
            String json, TypeReference<T> typeReference) {

        try {
            return OBJECT_MAPPER.readValue(json, typeReference);

        } catch (JsonProcessingException exception) {
            throw new IllegalArgumentException(
                    "Unable to deserialize JSON into the requested type.",
                    exception);
        }
    }

    public static JsonNode toJsonNode(String json) {

        try {
            return OBJECT_MAPPER.readTree(json);

        } catch (JsonProcessingException exception) {
            throw new IllegalArgumentException(
                    "Invalid JSON content.",
                    exception);
        }
    }
}
