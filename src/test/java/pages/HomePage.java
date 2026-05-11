package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By loginButton = By.id("login2");
    By logoutButton = By.id("logout2");
    By welcomeUser = By.id("nameofuser");

    By phonesCategory =
            By.linkText("Phones");

    By laptopsCategory =
            By.linkText("Laptops");

    By homeButton =
            By.id("nava");

    // Methods
    public void clickLogin() {
        click(loginButton);
    }

    public void clickLogout() {
        click(logoutButton);
    }

    public String getWelcomeText() {
        return getText(welcomeUser);
    }

    public void clickPhones() {
        click(phonesCategory);
    }

    public void clickLaptops() {
        click(laptopsCategory);
    }

    public void clickHome() {
        click(homeButton);
    }
}