package forms;

import base.TestBase;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FormPage;
import utils.DriverFactory;

@Epic("Form Submission")
public class FormTests extends TestBase {
    @Description("Verify form with valid credentials")
    @Test
    public void formTest() {
        DriverFactory.getDriver().get("https://demoqa.com/automation-practice-form");

        FormPage formPage = new FormPage(DriverFactory.getDriver());

        Allure.step("Enter valid credentials", () -> {
            formPage.enterFirstName("Ketevani")
                    .enterLastName("Samukashvili")
                    .enterEmail("22100507@ibsu.edu.ge")
                    .selectGenderFemale()
                    .enterPhone("5555555555")
                    .enterDateOfBirth("18 Aug 2004")
                    .enterSubject("Computer Science")
                    .selectHobbyReading()
                    .enterAddress("Address")
                    .submitForm();
        });


        Allure.step("Verify submission modal is displayed", () -> {
            Assert.assertTrue(formPage.isModalDisplayed());
        });
    }
}
