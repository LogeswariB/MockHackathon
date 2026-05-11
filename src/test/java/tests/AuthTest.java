package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginModalPage;

import java.time.Duration;

public class AuthTest extends BaseTest {

    @Test
    public void signupAndLoginTest() {

        LoginModalPage login =
                new LoginModalPage(driver);

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(20));

        String username =
                "user" + System.currentTimeMillis();

        String password = "test123";

        // Signup
        login.clickSignUpLink();
        login.enterSignupUsername(username);
        login.enterSignupPassword(password);
        login.clickSignupButton();

        // Handle signup alert
        Alert signUpAlert =
                wait.until(
                        ExpectedConditions.alertIsPresent());

        String signupMessage =
                signUpAlert.getText();

        signUpAlert.accept();

        Assert.assertTrue(
                signupMessage.equals(
                        "Sign up successful.")
                        || signupMessage.equals(
                        "This user already exist."));

        // Login
        login.clickLoginLink();

        login.enterUsername(username);
        login.enterPassword(password);
        login.clickLoginButton();

        // Wait for Welcome text
        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.id("nameofuser")));

        String welcomeText =
                driver.findElement(
                                By.id("nameofuser"))
                        .getText();

        Assert.assertTrue(
                welcomeText.contains("Welcome"));

        // TEMPORARY FAIL FOR SCREENSHOT TEST
       //Assert.assertEquals(
               // "hello",
              //"hi");
    }


    @Test
    public void invalidLoginTest() {

        LoginModalPage login =
                new LoginModalPage(driver);

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        // Click Login
        login.clickLoginLink();

        // Wrong username
        login.enterUsername("wronguser");

        // Wrong password
        login.enterPassword("wrongpass");

        // Click Login
        login.clickLoginButton();

        // Wait alert
        Alert alert =
                wait.until(
                        ExpectedConditions.alertIsPresent());

        String alertText =
                alert.getText();

        Assert.assertEquals(
                alertText,
                "Wrong password.");

        alert.accept();
    }


    @Test
    public void logoutTest() {

        LoginModalPage login =
                new LoginModalPage(driver);

        HomePage home =
                new HomePage(driver);

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(20));

        String username =
                "user" + System.currentTimeMillis();

        String password = "test123";

        // Signup
        login.clickSignUpLink();
        login.enterSignupUsername(username);
        login.enterSignupPassword(password);
        login.clickSignupButton();

        Alert signUpAlert =
                wait.until(
                        ExpectedConditions.alertIsPresent());

        signUpAlert.accept();

        // Login
        login.clickLoginLink();
        login.enterUsername(username);
        login.enterPassword(password);
        login.clickLoginButton();

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.id("nameofuser")));

        // Logout
        home.clickLogout();

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.id("login2")));

        Assert.assertTrue(
                driver.findElement(
                                By.id("login2"))
                        .isDisplayed());
    }
}