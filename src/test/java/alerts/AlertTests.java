package alerts;

import base.TestBase;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertPage;
import utils.DriverFactory;

@Epic("Alerts")
public class AlertTests extends TestBase {
    @Description("Verify that the alert input is displayed in result text after accepting")
    @Test
    public void alertTest() {
        DriverFactory.getDriver().get("https://demo.automationtesting.in/Alerts.html");

        AlertPage alertPage = new AlertPage(DriverFactory.getDriver());
        alertPage.openTextBoxAlert()
                .handleAlert("Keti Samukashvili");

        Assert.assertTrue(alertPage.isResultDisplayed());
    }
}
