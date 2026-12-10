package com.alkalin.demoqa.pages;

import com.alkalin.demoqa.config.FrameworkConfig;
import org.openqa.selenium.WebDriver;

/**
 * Represents the DemoQA home page.
 */
public class HomePage extends BasePage {

    /**
     * Initializes the DemoQA home page.
     *
     * @param driver the WebDriver instance
     * @param frameworkConfig the framework configuration
     */
    public HomePage(WebDriver driver, FrameworkConfig frameworkConfig) {
        super(driver, frameworkConfig.getBaseUrl(), frameworkConfig);
    }
}
