package tests;

import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegistrationPage;
import utilities.Driver;
import utilities.ExtentReportManager;

public class US03Test {

    @Test
    void US_03_test01_placeholderDisplayed() {
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");
        ExtentReportManager.log(Status.INFO, "Navigated to: " + Driver.getDriver().getCurrentUrl());

        // Placeholder checks
        Assert.assertTrue(registrationPage.isFirstNamePlaceholderDisplayed(), "First Name placeholder is not displayed");
        Assert.assertTrue(registrationPage.isLastNamePlaceholderDisplayed(), "Last Name placeholder is not displayed");

        Driver.closeDriver();
    }

    @Test
    void US_03_test02_requiredFields() {
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");
        ExtentReportManager.log(Status.INFO, "Navigated to: " + Driver.getDriver().getCurrentUrl());

        // First Name required
        registrationPage.enterFirstName("");
        registrationPage.enterLastName("Smith");
        registrationPage.selectGender();
        registrationPage.selectJobTitle("developer");
        registrationPage.enterUsername();
        registrationPage.enterEmail();
        registrationPage.enterPassword();
        registrationPage.clickRegister();
        Assert.assertEquals(registrationPage.firstName.getAttribute("validationMessage"), "Please fill out this field.");

        registrationPage.clearAllFieldsExceptCV();

        // Last Name required
        registrationPage.enterFirstName("John");
        registrationPage.enterLastName("");
        registrationPage.selectGender();
        registrationPage.selectJobTitle("developer");
        registrationPage.enterUsername();
        registrationPage.enterEmail();
        registrationPage.enterPassword();
        registrationPage.clickRegister();
        Assert.assertEquals(registrationPage.lastName.getAttribute("validationMessage"), "Please fill out this field.");

        Driver.closeDriver();
    }

    @Test
    void US_03_test03_invalidCharacters() {
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");
        ExtentReportManager.log(Status.INFO, "Navigated to: " + Driver.getDriver().getCurrentUrl());

        String[][] invalidNames = {
                {"John123", "Smith"},
                {"John", "Smith@!"}
        };

        for (String[] names : invalidNames) {
            registrationPage.enterFirstName(names[0]);
            registrationPage.enterLastName(names[1]);
            registrationPage.selectGender();
            registrationPage.selectJobTitle("developer");
            registrationPage.enterUsername();
            registrationPage.enterEmail();
            registrationPage.enterPassword();
            registrationPage.clickRegister();

            if (!names[0].matches("[A-Za-z]+")) {
                Assert.assertEquals(registrationPage.firstName.getAttribute("validationMessage"), "Please match the requested format.");
            }
            if (!names[1].matches("[A-Za-z]+")) {
                Assert.assertEquals(registrationPage.lastName.getAttribute("validationMessage"), "Please match the requested format.");
            }

            registrationPage.clearAllFieldsExceptCV();
        }

        Driver.closeDriver();
    }

    @Test
    void US_03_test04_validInput() {
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");
        ExtentReportManager.log(Status.INFO, "Navigated to: " + Driver.getDriver().getCurrentUrl());

        // Valid input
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
}
