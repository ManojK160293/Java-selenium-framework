package com.selenium.tests;

import com.selenium.base.BaseTest;
import com.selenium.pages.HomePage;
import com.selenium.pages.SearchResultsPage;
import com.selenium.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for Product Page
 */
public class ProductPageTest extends BaseTest {

    /**
     * Test 1: Verify product details are displayed
     */
    @Test(description = "Verify product details are displayed")
    public void testProductDetailsDisplayed() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResults = new SearchResultsPage(driver);
        ProductPage productPage = new ProductPage(driver);
        
        try {
            logger.info("Starting test: testProductDetailsDisplayed");
            homePage.searchProduct("laptop");
            searchResults.clickOnFirstProduct();
            
            Assert.assertTrue(productPage.isProductImageDisplayed(), 
                "Product image should be displayed");
            String productTitle = productPage.getProductTitle();
            Assert.assertNotNull(productTitle, "Product title should not be null");
            logger.info("Product title: " + productTitle);
            logger.info("✓ Test passed: Product details verified");
        } catch (AssertionError e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testProductDetailsDisplayed");
            throw e;
        }
    }

    /**
     * Test 2: Verify product price is displayed
     */
    @Test(description = "Verify product price is displayed")
    public void testProductPriceDisplayed() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResults = new SearchResultsPage(driver);
        ProductPage productPage = new ProductPage(driver);
        
        try {
            logger.info("Starting test: testProductPriceDisplayed");
            homePage.searchProduct("phone");
            searchResults.clickOnFirstProduct();
            
            String price = productPage.getProductPrice();
            Assert.assertNotNull(price, "Price should not be null");
            Assert.assertFalse(price.isEmpty(), "Price should not be empty");
            logger.info("Product price: " + price);
            logger.info("✓ Test passed: Product price verified");
        } catch (AssertionError e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testProductPriceDisplayed");
            throw e;
        }
    }

    /**
     * Test 3: Add product to cart with quantity
     */
    @Test(description = "Add product to cart with quantity")
    public void testAddProductToCartWithQuantity() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResults = new SearchResultsPage(driver);
        ProductPage productPage = new ProductPage(driver);
        
        try {
            logger.info("Starting test: testAddProductToCartWithQuantity");
            homePage.searchProduct("tablet");
            searchResults.clickOnFirstProduct();
            
            productPage.setQuantity("3");
            productPage.clickAddToCart();
            
            Assert.assertTrue(productPage.isSuccessMessageDisplayed(), 
                "Success message should be displayed");
            logger.info("✓ Test passed: Product added to cart with quantity");
        } catch (AssertionError e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testAddProductToCartWithQuantity");
            throw e;
        }
    }

    /**
     * Test 4: Add product to wishlist
     */
    @Test(description = "Add product to wishlist")
    public void testAddProductToWishlist() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResults = new SearchResultsPage(driver);
        ProductPage productPage = new ProductPage(driver);
        
        try {
            logger.info("Starting test: testAddProductToWishlist");
            homePage.searchProduct("smartwatch");
            searchResults.clickOnFirstProduct();
            
            productPage.clickAddToWishlist();
            Assert.assertTrue(productPage.isSuccessMessageDisplayed(), 
                "Success message should be displayed");
            logger.info("✓ Test passed: Product added to wishlist");
        } catch (AssertionError e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testAddProductToWishlist");
            throw e;
        }
    }

    /**
     * Test 5: Verify product description
     */
    @Test(description = "Verify product description")
    public void testProductDescriptionDisplayed() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResults = new SearchResultsPage(driver);
        ProductPage productPage = new ProductPage(driver);
        
        try {
            logger.info("Starting test: testProductDescriptionDisplayed");
            homePage.searchProduct("monitor");
            searchResults.clickOnFirstProduct();
            
            String description = productPage.getProductDescription();
            Assert.assertNotNull(description, "Description should not be null");
            Assert.assertFalse(description.isEmpty(), "Description should not be empty");
            logger.info("Product description: " + description);
            logger.info("✓ Test passed: Product description verified");
        } catch (AssertionError e) {
            logger.error("✗ Test failed: " + e.getMessage());
            takeScreenshot("testProductDescriptionDisplayed");
            throw e;
        }
    }
}
