package com.alkalin.demoqa.tests;

import com.alkalin.demoqa.pages.HomePage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Contains smoke tests for verifying the basic framework functionality.
 */
public class FrameworkSmokeTest extends BaseTest {

    /**
     * Verifies that the browser can open the DemoQA website.
     */
    @Test
    void testOpenDemoQa() {
        HomePage homePage = new HomePage(driver, frameworkConfig);
        homePage.open();
        assertEquals(
                "demosite",
                driver.getTitle(),
                "The page title does not match"
        );
    }
}
