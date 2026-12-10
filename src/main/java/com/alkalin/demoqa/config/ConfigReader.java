package com.alkalin.demoqa.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Reads application settings from a properties file.
 */
public class ConfigReader {

    private final Properties properties;

    /**
     * Initializes the property's container.
     */
    public ConfigReader() {
        this.properties = new Properties();

        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream("config/config.properties")) {

            if (input == null) {
                throw new IllegalStateException(
                        "Configuration file 'config/config.properties' was not found."
                );
            }

            properties.load(input);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to load configuration file.", e
            );
        }
    }

    /**
     * Returns a configuration value by its key.
     *
     * @param key the configuration property key
     * @return the configuration value
     * @throws IllegalArgumentException if the property is not found
     */
    public String getProperty(String key) {
        String value = properties.getProperty(key);

        if (value == null) {
            throw new IllegalArgumentException(
                    "Configuration property '" + key + "' was not found."
            );
        }

        return value;
    }
}
