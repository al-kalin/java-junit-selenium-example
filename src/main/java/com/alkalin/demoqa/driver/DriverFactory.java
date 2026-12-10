package com.alkalin.demoqa.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Creates WebDriver instances for browser automation.
 *
 * <p>This class centralizes browser driver creation.</p>
 */
public class DriverFactory {

    /**
     * Creates a new Chrome browser session.
     *
     * @return a new ChromeDriver instance as a WebDriver
     */
    public WebDriver createDriver() {
        WebDriver driver = new ChromeDriver();

        return driver;
    }
}
