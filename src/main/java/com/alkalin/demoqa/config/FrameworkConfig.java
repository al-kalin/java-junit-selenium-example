package com.alkalin.demoqa.config;

/**
 * Provides typed configuration values for the test framework.
 *
 * <p>This class converts raw configuration values into appropriate Java types.</p>
 */
public class FrameworkConfig {

    private final ConfigReader configReader;

    /**
     * Initializes the framework configuration.
     */
    public FrameworkConfig() {
        this.configReader = new ConfigReader();
    }

    /**
     * Returns the browser name specified in the configuration.
     *
     * @return the configured browser name
     */
    public String getBrowser() {
        return configReader.getProperty("browser");
    }

    /**
     * Returns the base URL specified in the configuration.
     *
     * @return the configured base URL
     */
    public String getBaseUrl() {
        return configReader.getProperty("base.url");
    }

    /**
     * Returns the explicit wait timeout in seconds.
     *
     * @return the configured timeout in seconds
     */
    public int getTimeout() {
        return Integer.parseInt(configReader.getProperty("timeout"));
    }

    /**
     * Returns whether the browser should run in headless mode.
     *
     * @return true if headless mode is enabled, otherwise false
     */
    public boolean isHeadless() {
        return Boolean.parseBoolean(configReader.getProperty("headless"));
    }
}
