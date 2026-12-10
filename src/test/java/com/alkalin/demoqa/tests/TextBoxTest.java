package com.alkalin.demoqa.tests;

import com.alkalin.demoqa.models.UserData;
import com.alkalin.demoqa.pages.TextBoxPage;
import com.alkalin.demoqa.utils.TestDataFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Contains tests for the DemoQA Text Box page.
 */
public class TextBoxTest extends BaseTest {

    /**
     * Verifies that the Text Box form displays the submitted user data.
     */
    @Test
    void shouldDisplaySubmittedUserData() {
        UserData expectedData = TestDataFactory.createUserData();

        TextBoxPage textBoxPage = new TextBoxPage(driver, frameworkConfig);

        textBoxPage.open();
        textBoxPage.submitForm(expectedData);

        UserData actualData = textBoxPage.getSubmittedData();

        assertEquals(
                expectedData,
                actualData,
                "Submitted user data does not match the displayed data."
        );
    }
}
