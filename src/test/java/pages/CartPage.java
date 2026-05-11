package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By cartButton = By.id("cartur");

    // Methods
    public void clickCart() {
        click(cartButton);
    }
}