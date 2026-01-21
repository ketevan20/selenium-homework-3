package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertPage extends BasePage {

    private By alertWithTextboxTab = By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]");
    private By alertButton = By.xpath("//*[@id=\"Textbox\"]/button");
    private By resultText = By.id("demo1");

    public AlertPage (WebDriver driver) {
        super(driver);
    }

    public AlertPage openTextBoxAlert() {
        click(alertWithTextboxTab);
        return this;
    }

    public AlertPage handleAlert(String text) {
        click(alertButton);
        Alert alert = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
        return this;
    }

    public boolean isResultDisplayed() {
        return !getText(resultText).isEmpty();
    }
}
