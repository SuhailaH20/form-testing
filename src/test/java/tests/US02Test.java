package tests;

import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegistrationPage;
import utilities.Driver;
import utilities.ExtentReportManager;

public class US02Test {

    @Test
    void US_02_test01_validSSN() {
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");
        ExtentReportManager.log(Status.INFO, "Navigated to: " + Driver.getDriver().getCurrentUrl());

        // Enter valid SSN and complete rest of form with happy path
        registrationPage.enterSSN("123-45-6789");
        registrationPage.enterFirstName("John");
        registrationPage.enterLastName("Smith");
        registrationPage.selectGender();
        registrationPage.selectJobTitle("developer");
        registrationPage.enterUsername();
        registrationPage.enterEmail();
        registrationPage.enterPassword();
        registrationPage.clickRegister();

        String alert = Driver.getDriver().switchTo().alert().getText();
        Assert.assertEquals(alert, "Form submitted!");
        Driver.getDriver().switchTo().alert().accept();

        Driver.closeDriver();
    }

    @Test
    void US_02_test02_invalidFormats() {
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");
        ExtentReportManager.log(Status.INFO, "Navigated to: " + Driver.getDriver().getCurrentUrl());

        String[] invalidSSNs = {"123456789", "123-45-678", "123-45-678s", "123-45-678$"};

        for (String ssn : invalidSSNs) {
            registrationPage.enterSSN(ssn);
            registrationPage.enterFirstName("John");
            registrationPage.enterLastName("Smith");
            registrationPage.selectGender();
            registrationPage.selectJobTitle("developer");
            registrationPage.enterUsername();
            registrationPage.enterEmail();
            registrationPage.enterPassword();
            registrationPage.clickRegister();

            Assert.assertEquals(registrationPage.ssn.getAttribute("validationMessage"), "Please match the requested format.");
            registrationPage.clearAllFieldsExceptCV();
        }

        Driver.closeDriver();
    }

    @Test
    void US_02_test03_placeholderDisplayed() {
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");
        ExtentReportManager.log(Status.INFO, "Navigated to: " + Driver.getDriver().getCurrentUrl());

        Assert.assertTrue(registrationPage.isSsnPlaceholderDisplayed(), "SSN placeholder is not displayed");

        Driver.closeDriver();
    }

    @Test
    void US_02_test04_requiredField() {
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");
        ExtentReportManager.log(Status.INFO, "Navigated to: " + Driver.getDriver().getCurrentUrl());

        // Submit without SSN
        registrationPage.clickRegister();
        Assert.assertEquals(registrationPage.ssn.getAttribute("validationMessage"), "Please fill out this field.");

        Driver.closeDriver();
    }
}
