package com.selenium.pages;

import com.selenium.base.BaseTest;
import com.selenium.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Home Page Object Model class
 */
public class HomePage {
    private static final Logger logger = LogManager.getLogger(HomePage.class);
    private WebDriver driver;

    // Locators
    private By searchInputField = By.id("search");
    private By searchButton = By.id("searchBtn");
    private By productsLink = By.linkText("Products");
    private By aboutLink = By.linkText("About");
    private By contactLink = By.linkText("Contact");
    private By cartIcon = By.className("cart-icon");
    private By welcomeMessage = By.className("welcome-message");
    private By salesBanner = By.className("sales-banner");

    /**
     * Constructor
     */
    public HomePage(WebDriver driver) {
        this.driver = driver;
        logger.info("HomePage initialized");
    }

    /**
     * Search for a product
     * @param productName Product name to search
     */
    public void searchProduct(String productName) {
        try {
            logger.info("Searching for product: " + productName);
            WaitUtils.waitForElementToBeVisible(driver, searchInputField).sendKeys(productName);
            WaitUtils.waitForElementToBeClickable(driver, searchButton).click();
        } catch (Exception e) {
            logger.error("Error searching for product: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Click on Products link
     */
    public void clickOnProducts() {
        try {
            logger.info("Clicking on Products link");
            WaitUtils.waitForElementToBeClickable(driver, productsLink).click();
        } catch (Exception e) {
            logger.error("Error clicking on Products link: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Click on About link
     */
    public void clickOnAbout() {
        try {
            logger.info("Clicking on About link");
            WaitUtils.waitForElementToBeClickable(driver, aboutLink).click();
        } catch (Exception e) {
            logger.error("Error clicking on About link: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Click on Contact link
     */
    public void clickOnContact() {
        try {
            logger.info("Clicking on Contact link");
            WaitUtils.waitForElementToBeClickable(driver, contactLink).click();
        } catch (Exception e) {
            logger.error("Error clicking on Contact link: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Click on Cart icon
     */
    public void clickOnCart() {
        try {
            logger.info("Clicking on Cart icon");
            WaitUtils.waitForElementToBeClickable(driver, cartIcon).click();
        } catch (Exception e) {
            logger.error("Error clicking on Cart icon: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Verify welcome message is displayed
     * @return true if welcome message is visible
     */
    public boolean isWelcomeMessageDisplayed() {
        try {
            logger.info("Verifying welcome message is displayed");
            return WaitUtils.waitForElementToBeVisible(driver, welcomeMessage).isDisplayed();
        } catch (Exception e) {
            logger.error("Welcome message not displayed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get welcome message text
     * @return Welcome message text
     */
    public String getWelcomeMessage() {
        try {
            logger.info("Getting welcome message text");
            return WaitUtils.waitForElementToBeVisible(driver, welcomeMessage).getText();
        } catch (Exception e) {
            logger.error("Error getting welcome message: " + e.getMessage());
            throw e;
        }
    }
}
