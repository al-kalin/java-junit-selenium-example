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
}
