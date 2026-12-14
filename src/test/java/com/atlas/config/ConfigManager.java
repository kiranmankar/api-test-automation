
package com.atlas.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import com.atlas.constants.FrameworkConstants;

public final class ConfigManager {

    private static final Properties PROPERTIES = new Properties();

    static {
        loadProperties();
    }

    private ConfigManager() {
        // Prevent object creation
    }

    private static void loadProperties() {

        try (InputStream inputStream =
                ConfigManager.class.getClassLoader()
                        .getResourceAsStream(
                                FrameworkConstants.CONFIG_FILE_PATH)) {

            if (inputStream == null) {
                throw new IllegalStateException(
                        "Configuration file not found: "
                                + FrameworkConstants.CONFIG_FILE_PATH);
            }

            PROPERTIES.load(inputStream);

        } catch (IOException exception) {

            throw new IllegalStateException(
                    "Unable to load configuration properties.",
                    exception);
        }
    }

    public static String getProperty(String key) {

        String systemValue = System.getProperty("api." + key);

        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue.trim();
        }

        String value = PROPERTIES.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Missing configuration property: " + key);
        }

        return value.trim();
    }

    public static String getProperty(
            String key, String defaultValue) {

        String systemValue = System.getProperty("api." + key);

        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue.trim();
        }

        return PROPERTIES.getProperty(key, defaultValue).trim();
    }

    public static int getIntProperty(String key) {

        try {
            return Integer.parseInt(getProperty(key));

        } catch (NumberFormatException exception) {

            throw new IllegalArgumentException(
                    "Invalid integer configuration value: " + key,
                    exception);
        }
    }

    public static long getLongProperty(String key) {

        try {
            return Long.parseLong(getProperty(key));

        } catch (NumberFormatException exception) {

            throw new IllegalArgumentException(
                    "Invalid long configuration value: " + key,
                    exception);
        }
    }

    public static boolean getBooleanProperty(String key) {

        String value = getProperty(key);

        if (!value.equalsIgnoreCase("true")
                && !value.equalsIgnoreCase("false")) {

            throw new IllegalArgumentException(
                    "Invalid boolean configuration value: " + key);
        }

        return Boolean.parseBoolean(value);
    }
}
