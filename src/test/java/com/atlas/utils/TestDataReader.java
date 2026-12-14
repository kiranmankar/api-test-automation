
package com.atlas.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import com.fasterxml.jackson.databind.JsonNode;

public final class TestDataReader {

    private static final String TEST_DATA_DIRECTORY = "testdata/";

    private TestDataReader() {
        // Prevent object creation
    }

    public static String readFile(String fileName) {

        String resourcePath = TEST_DATA_DIRECTORY + fileName;

        try (InputStream inputStream =
                TestDataReader.class.getClassLoader()
                        .getResourceAsStream(resourcePath)) {

            if (inputStream == null) {
                throw new IllegalArgumentException(
                        "Test data file not found: " + resourcePath);
            }

            return new String(
                    inputStream.readAllBytes(),
                    StandardCharsets.UTF_8);

        } catch (IOException exception) {

            throw new IllegalStateException(
                    "Unable to read test data file: " + resourcePath,
                    exception);
        }
    }

    public static JsonNode readJson(String fileName) {

        return JsonUtils.toJsonNode(readFile(fileName));
    }
}
