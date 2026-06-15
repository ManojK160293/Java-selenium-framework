package com.selenium.base;

import com.selenium.utils.ConfigReader;
import com.selenium.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Base Test class for all test classes
 */
public class BaseTest {
    protected WebDriver driver;
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    /**
     * Setup method - runs before each test class
     */
    @BeforeClass
    public void setUp() {
        try {
            String browser = ConfigReader.getProperty("browser");
            String baseUrl = ConfigReader.getProperty("baseUrl");

            logger.info("Initializing driver for browser: " + browser);
            driver = DriverFactory.initializeDriver(browser);
            driver.navigate().to(baseUrl);
            logger.info("Navigated to: " + baseUrl);
        } catch (Exception e) {
            logger.error("Error in setUp: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * TearDown method - runs after each test class
     */
    @AfterClass
    public void tearDown() {
        try {
            logger.info("Closing driver");
            DriverFactory.closeDriver();
        } catch (Exception e) {
            logger.error("Error in tearDown: " + e.getMessage());
        }
    }

    /**
     * Take screenshot on failure
     */
    protected void takeScreenshot(String testName) {
        try {
            ScreenshotUtil.takeScreenshot(driver, testName);
        } catch (Exception e) {
            logger.error("Error taking screenshot: " + e.getMessage());
        }
    }
}
