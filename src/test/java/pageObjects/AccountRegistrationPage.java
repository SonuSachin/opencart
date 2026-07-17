package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

    // Constructor
    public AccountRegistrationPage(WebDriver driver) {
        super(driver);
    }

    // ===========================
    // Locators
    // ===========================

    @FindBy(name = "firstname")
    private WebElement txtFirstname;

    @FindBy(name = "lastname")
    private WebElement txtLastname;

    @FindBy(name = "email")
    private WebElement txtEmail;

    @FindBy(name = "telephone")
    private WebElement txtTelephone;

    @FindBy(name = "password")
    private WebElement txtPassword;

    @FindBy(name = "confirm")
    private WebElement txtConfirm;

    @FindBy(xpath = "//input[@name='newsletter' and @value='1']")
    private WebElement rdBtnNewsletter;

    @FindBy(name = "agree")
    private WebElement chkAgree;

    @FindBy(xpath = "//input[@value='Continue']")
    private WebElement btnContinue;

    @FindBy(xpath = "//h1[text()='Your Account Has Been Created!']")
    private WebElement msgConfirmation;

    // ===========================
    // Action Methods
    // ===========================

    public void setFirstname(String fname) {
        txtFirstname.sendKeys(fname);
    }

    public void setLastname(String lname) {
        txtLastname.sendKeys(lname);
    }

    public void setEmail(String email) {
        txtEmail.sendKeys(email);
    }

    public void setTelephone(String phone) {
        txtTelephone.sendKeys(phone);
    }

    public void setPassword(String password) {
        txtPassword.sendKeys(password);
    }

    public void setConfirmPassword(String password) {
        txtConfirm.sendKeys(password);
    }

    public void clickNewsletter() {
        rdBtnNewsletter.click();
    }

    public void clickPrivacyPolicy() {
        chkAgree.click();
    }

    public void clickContinue() {
        btnContinue.click();
    }

    public String getConfirmationMsg() {
        return msgConfirmation.getText();
    }

}