package com.alkalin.demoqa.driver;

import com.alkalin.demoqa.config.FrameworkConfig;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * Creates WebDriver instances for browser automation.
 *
 * <p>This class centralizes browser driver creation.</p>
 */
public class DriverFactory {

    private final FrameworkConfig frameworkConfig;

    /**
     * Initializes the driver factory with framework configuration.
     *
     * @param frameworkConfig the framework configuration
     */
    public DriverFactory(FrameworkConfig frameworkConfig) {
        this.frameworkConfig = frameworkConfig;
    }

    /**
     * Creates a WebDriver instance for the configured browser.
     *
     * @return a WebDriver instance for the selected browser
     * @throws IllegalArgumentException if the configured browser is not supported
     */
    public WebDriver createDriver() {
        String browser = frameworkConfig.getBrowser();

        return switch (browser.toLowerCase()) {
            case "chrome" -> createChromeDriver();
            case "firefox" -> new FirefoxDriver();
            case "edge" -> new EdgeDriver();
            default -> throw new IllegalArgumentException(
                    "Unsupported browser: " + browser
            );
        };
    }

    /**
     * Creates a ChromeDriver instance with the configured browser options.
     *
     * @return a configured ChromeDriver instance
     */
    private WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();

        if (frameworkConfig.isHeadless()) {
            options.addArguments("--headless=new");
        }

        return new ChromeDriver(options);
    }
}
