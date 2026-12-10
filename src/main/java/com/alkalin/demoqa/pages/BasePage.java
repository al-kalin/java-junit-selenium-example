package com.alkalin.demoqa.pages;

import com.alkalin.demoqa.config.FrameworkConfig;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected WebDriver driver;
    protected String url;
    protected WebDriverWait wait;

    /**
     * Initializes the base page with WebDriver and framework configuration.
     *
     * @param driver the WebDriver instance
     * @param url the page URL
     * @param frameworkConfig the framework configuration
     */
    public BasePage(WebDriver driver, String url, FrameworkConfig frameworkConfig) {
        this.driver = driver;
        this.url = url;
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(frameworkConfig.getTimeout())
        );
    }

    public void open() {
        driver.get(url);
    }

    public WebElement waitForElementVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public List<WebElement> waitForElementsVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForElementPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public boolean waitForElementInvisibility(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Clicks an element after waiting until it becomes clickable.
     *
     * @param locator the locator used to find the element
     */
    public void click(By locator) {
        waitForElementClickable(locator).click();
    }

    /**
     * Enters text into an element after waiting until it becomes visible.
     *
     * @param locator the locator used to find the element
     * @param text the text to enter
     */
    public void sendKeys(By locator, String text) {
        waitForElementVisibility(locator).sendKeys(text);
    }

    /**
     * Gets the text of an element after waiting until it becomes visible.
     *
     * @param locator the locator used to find the element
     * @return the visible text of the element
     */
    public String getText(By locator) {
        return waitForElementVisibility(locator).getText();
    }

    /**
     * Gets the value of an element's attribute after waiting until it becomes visible.
     *
     * @param locator the locator used to find the element
     * @param attribute the name of the attribute
     * @return the value of the specified attribute
     */
    public String getAttribute(By locator, String attribute) {
        return waitForElementVisibility(locator).getAttribute(attribute);
    }

    /**
     * Checks whether an element is displayed on the page.
     *
     * @param locator the locator used to find the element
     * @return true if the element exists and is displayed, otherwise false
     */
    public boolean isDisplayed(By locator) {
        List<WebElement> elements = driver.findElements(locator);

        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }
}
