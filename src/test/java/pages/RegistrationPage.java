package pages;

import com.github.javafaker.Faker;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import utilities.Driver;

public class RegistrationPage {

    Faker faker = new Faker();

    public RegistrationPage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(id = "ssn")
    public WebElement ssn;

    @FindBy(xpath = "//input[@placeholder='123-45-6789']")
    public WebElement ssnPlaceholder;

    @FindBy(id = "firstName")
    public WebElement firstName;

    @FindBy(xpath = "//input[@placeholder='Enter your first name']")
    public WebElement firstNamePlaceholder;

    @FindBy(xpath = "//input[@placeholder='Enter your last name']")
    public WebElement lastNamePlaceholder;

    @FindBy(id = "lastName")
    public WebElement lastName;

    @FindBy(xpath = "//label[@for='female']")
    public WebElement gender;

    @FindBy(id = "job")
    public WebElement jobTitle;

    @FindBy(id = "cv")
    public WebElement cv;

    @FindBy(id = "username")
    public WebElement username;

    @FindBy(id = "email")
    public WebElement email;

    @FindBy(id = "password")
    public WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement registerButton;

    // 🔹 Atomic Field Methods
    public void enterSSN(String ssnValue) { ssn.sendKeys(ssnValue); }

    public void enterFirstName(String fn) { firstName.sendKeys(fn); }

    public void enterLastName(String ln) { lastName.sendKeys(ln); }

    public void selectGender() { gender.click(); }

    public void selectJobTitle(String job) { new Select(jobTitle).selectByValue(job); }

    public void enterUsername() { username.sendKeys(faker.name().username()); }

    public void enterEmail() { email.sendKeys(faker.internet().emailAddress()); }

    public void enterPassword() { password.sendKeys(faker.internet().password(8,16,true,true,true)); }

    public void clickRegister() { registerButton.click(); }

    // 🔹 Full Valid Registration (Happy Path)
    public void registerWithAllValidData() {
        enterSSN(faker.idNumber().ssnValid());
        enterFirstName(faker.name().firstName());
        enterLastName(faker.name().lastName());
        selectGender();
        selectJobTitle("developer");
        enterUsername();
        enterEmail();
        enterPassword();
        clickRegister();
    }

    // 🔹 Clear only text fields (not file input!)
    public void clearAllFieldsExceptCV() {
        ssn.clear();
        firstName.clear();
        lastName.clear();
        username.clear();
        email.clear();
        password.clear();
    }

    // 🔹 Placeholder Checks
    public boolean isFirstNamePlaceholderDisplayed(){ return firstNamePlaceholder.isDisplayed(); }

    public boolean isLastNamePlaceholderDisplayed(){ return lastNamePlaceholder.isDisplayed(); }

    public boolean isSsnPlaceholderDisplayed(){ return ssnPlaceholder.isDisplayed(); }
}
