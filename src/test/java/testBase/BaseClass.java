package testBase;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {

    // WebDriver declaration
    protected WebDriver driver;

    // Logger declaration
    public static Logger logger;

    @BeforeClass
    public void setup() {

        // Initialize logger
        logger = LogManager.getLogger(this.getClass());

        logger.info("******** Browser Started ********");

        // Launch Chrome browser
        driver = new ChromeDriver();

        // Delete all cookies
        driver.manage().deleteAllCookies();

        // Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open application
        driver.get("https://tutorialsninja.com/demo/");

        // Maximize browser
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {

        driver.quit();
        logger.info("Browser Closed Successfully");
        logger.info("*************** Test Execution Finished ***************");
    }

    // Generate random alphabetic string
    public String randomString() {
        return RandomStringUtils.secure().nextAlphabetic(5);
    }

    // Generate random numeric string
    public String randomNumber() {
        return RandomStringUtils.secure().nextNumeric(10);
    }

    // Generate random alphanumeric password
    public String randomAlphaNumeric() {
        return RandomStringUtils.secure().nextAlphanumeric(6);
    }
}