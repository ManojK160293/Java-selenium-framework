package com.selenium.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.time.Duration;

/**
 * Utility class for Explicit Waits
 */
public class WaitUtils {
    private static final Logger logger = LogManager.getLogger(WaitUtils.class);
    private static final int WAIT_TIME = 20; // seconds

    /**
     * Wait for element to be visible
     * @param driver WebDriver instance
     * @param locator Element locator
     * @return WebElement
     */
    public static WebElement waitForElementToBeVisible(WebDriver driver, By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIME));
            logger.info("Waiting for element to be visible: " + locator);
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (Exception e) {
            logger.error("Element not visible within wait time: " + locator);
            throw e;
        }
    }

    /**
     * Wait for element to be clickable
     * @param driver WebDriver instance
     * @param locator Element locator
     * @return WebElement
     */
    public static WebElement waitForElementToBeClickable(WebDriver driver, By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIME));
            logger.info("Waiting for element to be clickable: " + locator);
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (Exception e) {
            logger.error("Element not clickable within wait time: " + locator);
            throw e;
        }
    }

    /**
     * Wait for element to be present in DOM
     * @param driver WebDriver instance
     * @param locator Element locator
     * @return WebElement
     */
    public static WebElement waitForElementToBePresent(WebDriver driver, By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIME));
            logger.info("Waiting for element to be present: " + locator);
            return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (Exception e) {
            logger.error("Element not present within wait time: " + locator);
            throw e;
        }
    }

    /**
     * Wait for text to be present in element
     * @param driver WebDriver instance
     * @param locator Element locator
     * @param text Text to wait for
     */
    public static void waitForTextToBePresentInElement(WebDriver driver, By locator, String text) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIME));
            logger.info("Waiting for text '" + text + "' in element: " + locator);
            wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
        } catch (Exception e) {
            logger.error("Text not found within wait time: " + text);
            throw e;
        }
    }
}
