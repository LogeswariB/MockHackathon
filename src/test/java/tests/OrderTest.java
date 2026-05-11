package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.OrderModalPage;

import java.time.Duration;

public class OrderTest extends BaseTest {

    @Test
    public void emptyFieldsOrderTest() {

        CartPage cart =
                new CartPage(driver);

        OrderModalPage order =
                new OrderModalPage(driver);

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(20));

        // Open product
        wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        By.linkText(
                                                "Samsung galaxy s6")))
                .click();

        // Add to cart
        wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        By.linkText(
                                                "Add to cart")))
                .click();

        Alert alert =
                wait.until(
                        ExpectedConditions
                                .alertIsPresent());

        alert.accept();

        // Open cart
        cart.clickCart();

        // Wait cart page
        wait.until(
                ExpectedConditions
                        .elementToBeClickable(
                                By.xpath(
                                        "//button[text()='Place Order']")));

        // Click Place Order
        order.clickPlaceOrder();

        // Wait popup
        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.id("orderModal")));

        // Empty Name + Card
        order.enterCountry("India");
        order.enterCity("Chennai");
        order.enterMonth("08");
        order.enterYear("2026");

        // Click purchase
        order.clickPurchase();

        // Wait alert
        Alert orderAlert =
                wait.until(
                        ExpectedConditions
                                .alertIsPresent());

        // Get alert text
        String alertText =
                orderAlert.getText();

        // Verify alert
        Assert.assertEquals(
                alertText,
                "Please fill out Name and Creditcard.");

        // Accept alert
        orderAlert.accept();
    }
}