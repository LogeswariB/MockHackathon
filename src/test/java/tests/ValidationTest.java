package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginModalPage;

public class ValidationTest extends BaseTest {

    @Test
    public void modalFieldValidationTest() {

        LoginModalPage login =
                new LoginModalPage(driver);

        // Open Login popup
        login.clickLoginLink();

        // Enter values
        String username = "test123";
        String password = "pass123";

        login.enterUsername(username);
        login.enterPassword(password);

        // Get entered values
        String enteredUsername =
                driver.findElement(
                                By.id("loginusername"))
                        .getAttribute("value");

        String enteredPassword =
                driver.findElement(
                                By.id("loginpassword"))
                        .getAttribute("value");

        // Verify values retained
        Assert.assertEquals(
                enteredUsername,
                username);

        Assert.assertEquals(
                enteredPassword,
                password);
    }
}