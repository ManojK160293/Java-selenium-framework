package com.selenium.tests;

import com.selenium.base.BaseTest;
import com.selenium.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for Home Page
 */
public class HomePageTest extends BaseTest {

    /**
     * Test 1: Verify home page loads successfully
     */
    @Test(description = "Verify home page loads successfully")
    public void testHomePageLoadsSuccessfully() {
        HomePage homePage = new HomePage(driver);
        
        try {
            logger.info("Starting test: testHomePageLoadsSuccessfully");
            Assert.assertTrue(homePage.isWelcomeMessageDisplayed(), 
                "Welcome message should be displayed");
            logger.info("✓ Test passed: Home page loaded successfully");
        } catch (AssertionError e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testHomePageLoadsSuccessfully");
            throw e;
        }
    }

    /**
     * Test 2: Verify welcome message content
     */
    @Test(description = "Verify welcome message content")
    public void testWelcomeMessageContent() {
        HomePage homePage = new HomePage(driver);
        
        try {
            logger.info("Starting test: testWelcomeMessageContent");
            String welcomeMessage = homePage.getWelcomeMessage();
            Assert.assertNotNull(welcomeMessage, "Welcome message should not be null");
            Assert.assertFalse(welcomeMessage.isEmpty(), "Welcome message should not be empty");
            logger.info("Welcome message: " + welcomeMessage);
            logger.info("✓ Test passed: Welcome message verified");
        } catch (AssertionError e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testWelcomeMessageContent");
            throw e;
        }
    }

    /**
     * Test 3: Test search functionality
     */
    @Test(description = "Test search functionality")
    public void testSearchFunctionality() {
        HomePage homePage = new HomePage(driver);
        
        try {
            logger.info("Starting test: testSearchFunctionality");
            homePage.searchProduct("laptop");
            logger.info("✓ Test passed: Search performed successfully");
        } catch (Exception e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testSearchFunctionality");
            throw e;
        }
    }

    /**
     * Test 4: Navigate to Products page
     */
    @Test(description = "Navigate to Products page")
    public void testNavigateToProducts() {
        HomePage homePage = new HomePage(driver);
        
        try {
            logger.info("Starting test: testNavigateToProducts");
            homePage.clickOnProducts();
            logger.info("✓ Test passed: Navigated to Products page");
        } catch (Exception e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testNavigateToProducts");
            throw e;
        }
    }

    /**
     * Test 5: Navigate to About page
     */
    @Test(description = "Navigate to About page")
    public void testNavigateToAbout() {
        HomePage homePage = new HomePage(driver);
        
        try {
            logger.info("Starting test: testNavigateToAbout");
            homePage.clickOnAbout();
            logger.info("✓ Test passed: Navigated to About page");
        } catch (Exception e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testNavigateToAbout");
            throw e;
        }
    }
}
