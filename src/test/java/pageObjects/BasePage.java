package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {

    // WebDriver instance accessible by all child page classes
    protected WebDriver driver;

    // Constructor
    public BasePage(WebDriver driver) {

        // Assign the driver received from BaseClass/Test Case
        this.driver = driver;

        // Initialize all @FindBy elements of the child page
        PageFactory.initElements(driver, this);
    }
}