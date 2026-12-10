package com.alkalin.demoqa.tests;

import com.alkalin.demoqa.config.FrameworkConfig;
import com.alkalin.demoqa.driver.DriverFactory;
import org.openqa.selenium.WebDriver;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

public class BaseTest {

    protected WebDriver driver;
    protected DriverFactory driverFactory;
    protected FrameworkConfig frameworkConfig;

    /**
     * Initializes the test configuration and browser factory.
     */
    public BaseTest() {
        this.frameworkConfig = new FrameworkConfig();
        this.driverFactory = new DriverFactory(frameworkConfig);
    }

    /**
     * Creates a new browser instance before each test.
     */
    @BeforeEach
    public void setUp() {
        driver = driverFactory.createDriver();
    }

    /**
     * Closes the browser after each test.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
