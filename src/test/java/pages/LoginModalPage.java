package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginModalPage extends BasePage {

    public LoginModalPage(WebDriver driver) {
        super(driver);
    }

    // Signup locators
    By signUpLink = By.id("signin2");
    By signUsername = By.id("sign-username");
    By signPassword = By.id("sign-password");
    By signUpButton =
            By.xpath("//button[text()='Sign up']");

    // Login locators
    By loginLink = By.id("login2");
    By loginUsername = By.id("loginusername");
    By loginPassword = By.id("loginpassword");
    By loginButton =
            By.xpath("//button[text()='Log in']");

    // Signup methods
    public void clickSignUpLink() {
        click(signUpLink);
    }

    public void enterSignupUsername(
            String username) {

        type(signUsername, username);
    }

    public void enterSignupPassword(
            String password) {

        type(signPassword, password);
    }

    public void clickSignupButton() {
        click(signUpButton);
    }

    // Login methods
    public void clickLoginLink() {
        click(loginLink);
    }

    public void enterUsername(
            String username) {

        type(loginUsername, username);
    }

    public void enterPassword(
            String password) {

        type(loginPassword, password);
    }

    public void clickLoginButton() {
        click(loginButton);
    }
}