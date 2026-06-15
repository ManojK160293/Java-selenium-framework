package com.selenium.pages;

import com.selenium.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Product Page Object Model class
 */
public class ProductPage {
    private static final Logger logger = LogManager.getLogger(ProductPage.class);
    private WebDriver driver;

    // Locators
    private By productTitle = By.className("product-title");
    private By productPrice = By.className("product-price");
    private By productDescription = By.className("product-description");
    private By productRating = By.className("product-rating");
    private By quantityInput = By.id("quantity");
    private By addToCartButton = By.id("addToCartBtn");
    private By addToWishlistButton = By.id("addToWishlistBtn");
    private By successMessage = By.className("success-message");
    private By productImage = By.className("product-image");
    private By reviewsSection = By.className("reviews-section");

    /**
     * Constructor
     */
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        logger.info("ProductPage initialized");
    }

    /**
     * Get product title
     * @return Product title text
     */
    public String getProductTitle() {
        try {
            logger.info("Getting product title");
            return WaitUtils.waitForElementToBeVisible(driver, productTitle).getText();
        } catch (Exception e) {
            logger.error("Error getting product title: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Get product price
     * @return Product price text
     */
    public String getProductPrice() {
        try {
            logger.info("Getting product price");
            return WaitUtils.waitForElementToBeVisible(driver, productPrice).getText();
        } catch (Exception e) {
            logger.error("Error getting product price: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Get product description
     * @return Product description text
     */
    public String getProductDescription() {
        try {
            logger.info("Getting product description");
            return WaitUtils.waitForElementToBeVisible(driver, productDescription).getText();
        } catch (Exception e) {
            logger.error("Error getting product description: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Set quantity
     * @param quantity Quantity to set
     */
    public void setQuantity(String quantity) {
        try {
            logger.info("Setting quantity to: " + quantity);
            WaitUtils.waitForElementToBeVisible(driver, quantityInput).clear();
            WaitUtils.waitForElementToBeVisible(driver, quantityInput).sendKeys(quantity);
        } catch (Exception e) {
            logger.error("Error setting quantity: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Click Add to Cart button
     */
    public void clickAddToCart() {
        try {
            logger.info("Clicking Add to Cart button");
            WaitUtils.waitForElementToBeClickable(driver, addToCartButton).click();
        } catch (Exception e) {
            logger.error("Error clicking Add to Cart: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Click Add to Wishlist button
     */
    public void clickAddToWishlist() {
        try {
            logger.info("Clicking Add to Wishlist button");
            WaitUtils.waitForElementToBeClickable(driver, addToWishlistButton).click();
        } catch (Exception e) {
            logger.error("Error clicking Add to Wishlist: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Verify success message is displayed
     * @return true if success message is visible
     */
    public boolean isSuccessMessageDisplayed() {
        try {
            logger.info("Verifying success message is displayed");
            return WaitUtils.waitForElementToBeVisible(driver, successMessage).isDisplayed();
        } catch (Exception e) {
            logger.error("Success message not displayed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get success message text
     * @return Success message text
     */
    public String getSuccessMessage() {
        try {
            logger.info("Getting success message text");
            return WaitUtils.waitForElementToBeVisible(driver, successMessage).getText();
        } catch (Exception e) {
            logger.error("Error getting success message: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Verify product image is displayed
     * @return true if product image is visible
     */
    public boolean isProductImageDisplayed() {
        try {
            logger.info("Verifying product image is displayed");
            return WaitUtils.waitForElementToBeVisible(driver, productImage).isDisplayed();
        } catch (Exception e) {
            logger.error("Product image not displayed: " + e.getMessage());
            return false;
        }
    }
}
