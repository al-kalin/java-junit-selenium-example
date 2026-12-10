package com.alkalin.demoqa.locators;

import org.openqa.selenium.By;

/**
 * Contains locators for the DemoQA Text Box page.
 */
public final class TextBoxLocators {

    /**
     * Prevents instantiation of this utility class.
     */
    private TextBoxLocators() {
    }

    // Form fields
    public static final By FULL_NAME_INPUT = By.id("userName");
    public static final By EMAIL_INPUT = By.id("userEmail");
    public static final By CURRENT_ADDRESS_INPUT = By.id("currentAddress");
    public static final By PERMANENT_ADDRESS_INPUT = By.id("permanentAddress");
    public static final By SUBMIT_BUTTON = By.id("submit");

    // Output fields
    public static final By OUTPUT_NAME = By.id("name");
    public static final By OUTPUT_EMAIL = By.id("email");
    public static final By OUTPUT_CURRENT_ADDRESS = By.cssSelector("#output #currentAddress");
    public static final By OUTPUT_PERMANENT_ADDRESS = By.cssSelector("#output #permanentAddress");
}
