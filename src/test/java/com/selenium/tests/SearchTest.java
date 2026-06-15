package com.selenium.tests;

import com.selenium.base.BaseTest;
import com.selenium.pages.HomePage;
import com.selenium.pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for Search functionality
 */
public class SearchTest extends BaseTest {

    /**
     * Test 1: Verify search results are displayed
     */
    @Test(description = "Verify search results are displayed")
    public void testSearchResultsDisplayed() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResults = new SearchResultsPage(driver);
        
        try {
            logger.info("Starting test: testSearchResultsDisplayed");
            homePage.searchProduct("phone");
            Assert.assertTrue(searchResults.isSearchResultsDisplayed(), 
                "Search results should be displayed");
            logger.info("✓ Test passed: Search results displayed");
        } catch (AssertionError e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testSearchResultsDisplayed");
            throw e;
        }
    }

    /**
     * Test 2: Verify product count is greater than zero
     */
    @Test(description = "Verify product count is greater than zero")
    public void testProductCountGreaterThanZero() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResults = new SearchResultsPage(driver);
        
        try {
            logger.info("Starting test: testProductCountGreaterThanZero");
            homePage.searchProduct("tablet");
            int productCount = searchResults.getProductCount();
            Assert.assertGreater(productCount, 0, "Product count should be greater than 0");
            logger.info("✓ Test passed: Found " + productCount + " products");
        } catch (AssertionError e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testProductCountGreaterThanZero");
            throw e;
        }
    }

    /**
     * Test 3: Verify first product name is not empty
     */
    @Test(description = "Verify first product name is not empty")
    public void testFirstProductNameNotEmpty() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResults = new SearchResultsPage(driver);
        
        try {
            logger.info("Starting test: testFirstProductNameNotEmpty");
            homePage.searchProduct("camera");
            String productName = searchResults.getFirstProductName();
            Assert.assertNotNull(productName, "Product name should not be null");
            Assert.assertFalse(productName.isEmpty(), "Product name should not be empty");
            logger.info("Product name: " + productName);
            logger.info("✓ Test passed: Product name verified");
        } catch (AssertionError e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testFirstProductNameNotEmpty");
            throw e;
        }
    }

    /**
     * Test 4: Click on first product
     */
    @Test(description = "Click on first product")
    public void testClickOnFirstProduct() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResults = new SearchResultsPage(driver);
        
        try {
            logger.info("Starting test: testClickOnFirstProduct");
            homePage.searchProduct("watch");
            searchResults.clickOnFirstProduct();
            logger.info("✓ Test passed: Clicked on first product");
        } catch (Exception e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testClickOnFirstProduct");
            throw e;
        }
    }

    /**
     * Test 5: Add first product to cart
     */
    @Test(description = "Add first product to cart")
    public void testAddFirstProductToCart() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResults = new SearchResultsPage(driver);
        
        try {
            logger.info("Starting test: testAddFirstProductToCart");
            homePage.searchProduct("headphones");
            searchResults.addFirstProductToCart();
            logger.info("✓ Test passed: Product added to cart");
        } catch (Exception e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testAddFirstProductToCart");
            throw e;
        }
    }
}
