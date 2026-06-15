# Java Selenium Framework

A comprehensive, production-ready Selenium automation framework built with Java, TestNG, and Maven. This framework is designed for practicing web automation testing with the Page Object Model (POM) design pattern.

## Features

✅ **Page Object Model (POM)** - Maintains code readability and reduces maintenance
✅ **WebDriverManager** - Automatic browser driver management
✅ **Explicit Waits** - Proper wait strategies for reliable tests
✅ **TestNG** - Powerful test framework with advanced features
✅ **ExtentReports** - Beautiful HTML test reports
✅ **Log4j** - Comprehensive logging capabilities
✅ **Screenshot on Failure** - Automatic screenshots for debugging
✅ **ThreadLocal Driver** - Thread-safe WebDriver instance
✅ **Configuration Reader** - External properties file support
✅ **Utility Classes** - Common functions for wait, screenshot, and configuration

## Project Structure

```
java-selenium-framework/
├── src/
│   ├── main/java/com/selenium/
│   │   ├── base/
│   │   │   ├── BaseTest.java              # Base class for all tests
│   │   │   └── DriverFactory.java         # WebDriver initialization
│   │   ├── pages/
│   │   │   ├── HomePage.java              # Home page POM
│   │   │   ├── SearchResultsPage.java     # Search results page POM
│   │   │   └── ProductPage.java           # Product page POM
│   │   └── utils/
│   │       ├── ConfigReader.java          # Configuration reader
│   │       ├── WaitUtils.java             # Wait utilities
│   │       └── ScreenshotUtil.java        # Screenshot utility
│   └── test/
│       ├── java/com/selenium/tests/
│       │   ├── HomePageTest.java          # Home page tests
│       │   ├── SearchTest.java            # Search functionality tests
│       │   └── ProductPageTest.java       # Product page tests
│       └── resources/
│           └── config.properties          # Test configuration
├── pom.xml                                 # Maven configuration
├── testng.xml                              # TestNG configuration
└── README.md                               # This file
```

## Prerequisites

- **Java 11** or higher
- **Maven 3.6** or higher
- **Chrome/Firefox/Edge** browser installed

## Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/ManojK160293/java-selenium-framework.git
   cd java-selenium-framework
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

## Configuration

Edit `src/test/resources/config.properties` to customize:

```properties
# Browser type: chrome, firefox, edge
browser=chrome

# Practice website URL
baseUrl=https://practicetestautomation.com/

# Wait times (in seconds)
implicitWait=10
pageLoadTimeout=30
explicitWait=20
```

## Running Tests

### Run all tests
```bash
mvn test
```

### Run specific test class
```bash
mvn test -Dtest=HomePageTest
```

### Run specific test method
```bash
mvn test -Dtest=HomePageTest#testHomePageLoadsSuccessfully
```

### Run using TestNG XML
```bash
mvn test -DsuiteXmlFile=testng.xml
```

## Test Scenarios Covered

### Home Page Tests
- ✅ Verify home page loads successfully
- ✅ Verify welcome message content
- ✅ Test search functionality
- ✅ Navigate to Products page
- ✅ Navigate to About page

### Search Tests
- ✅ Verify search results are displayed
- ✅ Verify product count is greater than zero
- ✅ Verify first product name is not empty
- ✅ Click on first product
- ✅ Add first product to cart

### Product Page Tests
- ✅ Verify product details are displayed
- ✅ Verify product price is displayed
- ✅ Add product to cart with quantity
- ✅ Add product to wishlist
- ✅ Verify product description

## Key Classes Explanation

### BaseTest.java
Base class for all test classes. Handles driver initialization and cleanup.

```java
public class BaseTest {
    @BeforeClass
    public void setUp() { /* Initialize driver */ }
    
    @AfterClass
    public void tearDown() { /* Close driver */ }
}
```

### DriverFactory.java
Manages WebDriver instances using ThreadLocal for thread safety.

```java
public class DriverFactory {
    public static WebDriver initializeDriver(String browser) { /* ... */ }
    public static WebDriver getDriver() { /* ... */ }
    public static void closeDriver() { /* ... */ }
}
```

### Page Object Classes
Encapsulate page elements and actions using the POM pattern.

```java
public class HomePage {
    private WebDriver driver;
    private By searchInputField = By.id("search");
    
    public void searchProduct(String productName) { /* ... */ }
}
```

### WaitUtils.java
Provides explicit wait methods for reliable element interactions.

```java
public class WaitUtils {
    public static WebElement waitForElementToBeVisible(WebDriver driver, By locator)
    public static WebElement waitForElementToBeClickable(WebDriver driver, By locator)
    public static void waitForTextToBePresentInElement(WebDriver driver, By locator, String text)
}
```

## Best Practices Implemented

1. ✅ **Page Object Model** - Separates test logic from page elements
2. ✅ **DRY Principle** - Reusable utility methods to avoid code duplication
3. ✅ **Explicit Waits** - Uses WebDriverWait instead of Thread.sleep()
4. ✅ **Thread Safety** - ThreadLocal for WebDriver instances
5. ✅ **Logging** - Comprehensive logging with Log4j
6. ✅ **Screenshots** - Automatic screenshots on test failure
7. ✅ **Configuration Management** - External configuration file
8. ✅ **Meaningful Test Names** - Descriptive test names and assertions

## Practice Website

This framework is configured to work with: **https://practicetestautomation.com/**

You can modify `config.properties` to test with other websites.

## Troubleshooting

### Issue: WebDriver not found
**Solution:** WebDriverManager will automatically download the correct driver version. Ensure you have internet connectivity.

### Issue: Element not found
**Solution:** 
- Verify the locators in the page classes match the current website structure
- Check if explicit waits are sufficient
- Take screenshots to debug

### Issue: Tests timeout
**Solution:** Increase wait times in `config.properties`

## Dependencies

- **Selenium WebDriver 4.15.0** - Web automation
- **WebDriverManager 5.7.0** - Automatic driver management
- **TestNG 7.8.1** - Test framework
- **ExtentReports 5.1.1** - Reporting
- **Log4j 2.21.0** - Logging
- **Apache Commons IO 2.14.0** - File utilities

## Contributing

Feel free to fork this repository and submit pull requests with improvements!

## License

This project is open source and available under the MIT License.

## Author

**Manoj K** - Automation Testing Framework

## Learning Resources

- [Selenium WebDriver Documentation](https://www.selenium.dev/documentation/)
- [TestNG Documentation](https://testng.org/)
- [Page Object Model Pattern](https://www.selenium.dev/documentation/en/guidelines_and_recommendations/page_object_models/)
- [ExtentReports Documentation](https://www.extentreports.com/)

## Quick Start Guide

1. Clone the repository
2. Install Maven and Java 11+
3. Run `mvn clean install`
4. Run `mvn test`
5. Check test results and logs

Happy Testing! 🚀
