package com.selenium.pages;

import com.selenium.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.List;

/**
 * Search Results Page Object Model class
 */
public class SearchResultsPage {
    private static final Logger logger = LogManager.getLogger(SearchResultsPage.class);
    private WebDriver driver;

    // Locators
    private By searchResultsContainer = By.className("search-results");
    private By productItems = By.className("product-item");
    private By productName = By.className("product-name");
    private By productPrice = By.className("product-price");
    private By addToCartButton = By.className("add-to-cart-btn");
    private By noResultsMessage = By.className("no-results");
    private By filterButton = By.id("filterBtn");
    private By sortDropdown = By.id("sortBy");

    /**
     * Constructor
     */
    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        logger.info("SearchResultsPage initialized");
    }

    /**
     * Verify search results are displayed
     * @return true if results container is visible
     */
    public boolean isSearchResultsDisplayed() {
        try {
            logger.info("Verifying search results are displayed");
            return WaitUtils.waitForElementToBeVisible(driver, searchResultsContainer).isDisplayed();
        } catch (Exception e) {
            logger.error("Search results not displayed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get count of search results
     * @return Number of products found
     */
    public int getProductCount() {
        try {
            logger.info("Getting product count from search results");
            WaitUtils.waitForElementToBeVisible(driver, searchResultsContainer);
            List<WebElement> products = driver.findElements(productItems);
            logger.info("Found " + products.size() + " products");
            return products.size();
        } catch (Exception e) {
            logger.error("Error getting product count: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Get first product name
     * @return First product name
     */
    public String getFirstProductName() {
        try {
            logger.info("Getting first product name");
            List<WebElement> productNames = driver.findElements(productName);
            if (!productNames.isEmpty()) {
                return productNames.get(0).getText();
            }
        } catch (Exception e) {
            logger.error("Error getting product name: " + e.getMessage());
        }
        return "";
    }

    /**
     * Click on first product
     */
    public void clickOnFirstProduct() {
        try {
            logger.info("Clicking on first product");
            List<WebElement> products = driver.findElements(productItems);
            if (!products.isEmpty()) {
                products.get(0).click();
            }
        } catch (Exception e) {
            logger.error("Error clicking on first product: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Add first product to cart
     */
    public void addFirstProductToCart() {
        try {
            logger.info("Adding first product to cart");
            List<WebElement> addButtons = driver.findElements(addToCartButton);
            if (!addButtons.isEmpty()) {
                addButtons.get(0).click();
            }
        } catch (Exception e) {
            logger.error("Error adding product to cart: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Verify no results message is displayed
     * @return true if no results message is visible
     */
    public boolean isNoResultsMessageDisplayed() {
        try {
            logger.info("Checking for no results message");
            return WaitUtils.waitForElementToBeVisible(driver, noResultsMessage).isDisplayed();
        } catch (Exception e) {
            logger.error("No results message not found");
            return false;
        }
    }

    /**
     * Sort results by option
     * @param sortOption Sort option (price-low-high, price-high-low, newest)
     */
    public void sortResults(String sortOption) {
        try {
            logger.info("Sorting results by: " + sortOption);
            WaitUtils.waitForElementToBeClickable(driver, sortDropdown).click();
            By optionLocator = By.xpath("//option[@value='" + sortOption + "']");
            WaitUtils.waitForElementToBeClickable(driver, optionLocator).click();
        } catch (Exception e) {
            logger.error("Error sorting results: " + e.getMessage());
            throw e;
        }
    }
}
