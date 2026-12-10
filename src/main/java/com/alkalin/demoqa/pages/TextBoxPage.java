package com.alkalin.demoqa.pages;

import com.alkalin.demoqa.config.FrameworkConfig;
import com.alkalin.demoqa.locators.TextBoxLocators;
import com.alkalin.demoqa.models.UserData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Represents the DemoQA Text Box page.
 */
public class TextBoxPage extends BasePage {

    /**
     * Initializes the Text Box page.
     *
     * @param driver the WebDriver instance
     * @param frameworkConfig the framework configuration
     */
    public TextBoxPage(WebDriver driver, FrameworkConfig frameworkConfig) {
        super(driver, "https://demoqa.com/text-box", frameworkConfig);
    }

    /**
     * Fills in all fields of the Text Box form and submits it.
     *
     * @param userData the user data to enter into the form
     */
    public void submitForm(UserData userData) {
        sendKeys(TextBoxLocators.FULL_NAME_INPUT, userData.fullName());
        sendKeys(TextBoxLocators.EMAIL_INPUT, userData.email());
        sendKeys(TextBoxLocators.CURRENT_ADDRESS_INPUT, userData.currentAddress());
        sendKeys(TextBoxLocators.PERMANENT_ADDRESS_INPUT, userData.permanentAddress());

        click(TextBoxLocators.SUBMIT_BUTTON);
    }

    /**
     * Retrieves the value from a Text Box result field without its label.
     *
     * @param locator the locator of the result field
     * @return the submitted value without its label
     */
    private String getOutputValue(By locator) {
        String outputText = getText(locator);
        int separatorIndex = outputText.indexOf(':');

        return separatorIndex >= 0
                ? outputText.substring(separatorIndex + 1).trim()
                : outputText.trim();
    }

    /**
     * Retrieves the user data displayed after submitting the form.
     *
     * @return the submitted user data
     */
    public UserData getSubmittedData() {
        return new UserData(
                getOutputValue(TextBoxLocators.OUTPUT_NAME),
                getOutputValue(TextBoxLocators.OUTPUT_EMAIL),
                getOutputValue(TextBoxLocators.OUTPUT_CURRENT_ADDRESS),
                getOutputValue(TextBoxLocators.OUTPUT_PERMANENT_ADDRESS)
        );
    }
}
