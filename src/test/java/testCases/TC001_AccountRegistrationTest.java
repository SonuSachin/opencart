package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

    @Test
    public void verifyAccountRegistration() {

        HomePage hp = new HomePage(driver);
        hp.clickMyAccount();
        hp.clickRegister();

        AccountRegistrationPage regPage = new AccountRegistrationPage(driver);

        regPage.setFirstname(randomString().toUpperCase());
        regPage.setLastname(randomString().toUpperCase());
        regPage.setEmail(randomString() + "@gmail.com");
        regPage.setTelephone(randomNumber());

        String password = randomAlphaNumeric();

        regPage.setPassword(password);
        regPage.setConfirmPassword(password);

        regPage.clickNewsletter();
        regPage.clickPrivacyPolicy();

        regPage.clickContinue();

        String actualMessage = regPage.getConfirmationMsg();
        String expectedMessage = "Your Account Has Been Created!";

        Assert.assertEquals(actualMessage, expectedMessage,
                "Account registration failed.");
    }
}