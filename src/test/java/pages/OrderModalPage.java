package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderModalPage extends BasePage {

    public OrderModalPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By placeOrderButton =
            By.xpath("//button[text()='Place Order']");

    By nameField = By.id("name");
    By countryField = By.id("country");
    By cityField = By.id("city");
    By cardField = By.id("card");
    By monthField = By.id("month");
    By yearField = By.id("year");

    By purchaseButton =
            By.xpath("//button[text()='Purchase']");

    // Methods
    public void clickPlaceOrder() {
        click(placeOrderButton);
    }

    public void enterName(String name) {
        type(nameField, name);
    }

    public void enterCountry(String country) {
        type(countryField, country);
    }

    public void enterCity(String city) {
        type(cityField, city);
    }

    public void enterCard(String card) {
        type(cardField, card);
    }

    public void enterMonth(String month) {
        type(monthField, month);
    }

    public void enterYear(String year) {
        type(yearField, year);
    }

    public void clickPurchase() {
        click(purchaseButton);
    }
}