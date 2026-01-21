package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FormPage extends BasePage {

    private By firstName = By.id("firstName");
    private By lastName = By.id("lastName");
    private By email = By.id("userEmail");
    private By genderFemale = By.xpath("//label[text()='Female']");
    private By genderMale = By.xpath("//label[text()='Male']");
    private By phone = By.id("userNumber");
    private By dateOfBirth = By.id("dateOfBirthInput");
    private By subjectInput = By.id("subjectsInput");
    private By hobbyReading = By.xpath("//label[text()='Reading']");
    private By address = By.id("currentAddress");
    private By submitBtn = By.id("submit");
    private By modal = By.cssSelector(".modal-content");
    public FormPage (WebDriver driver) {
        super(driver);
    }
    public FormPage enterFirstName(String name) {
        type(firstName, name);
        return this;
    }

    public FormPage enterLastName(String name) {
        type(lastName, name);
        return this;
    }

    public FormPage enterEmail(String mail) {
        type(email, mail);
        return this;
    }

    public FormPage selectGenderFemale() {
        click(genderFemale);
        return this;
    }

    public FormPage selectGenderMale() {
        click(genderMale);
        return this;
    }

    public FormPage enterPhone(String number) {
        type(phone, number);
        return this;
    }

    public FormPage enterDateOfBirth(String date) {
        WebElement dob = driver.findElement(dateOfBirth);
        dob.sendKeys(date);
        dob.sendKeys(Keys.ENTER);
        return this;
    }

    public FormPage enterSubject(String subject) {
        WebElement sub = driver.findElement(subjectInput);
        sub.sendKeys(subject);
        sub.sendKeys(Keys.ENTER);
        return this;
    }

    public FormPage selectHobbyReading() {
        click(hobbyReading);
        return this;
    }

    public FormPage enterAddress(String addr) {
        type(address, addr);
        return this;
    }

    public FormPage submitForm() {
        click(submitBtn);
        return this;
    }

    public boolean isModalDisplayed() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(modal))
                .isDisplayed();
    }
}
