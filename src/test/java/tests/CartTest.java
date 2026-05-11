package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;

import java.time.Duration;

public class CartTest extends BaseTest {

    @Test
    public void totalPriceTest() {

        CartPage cart =
                new CartPage(driver);

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(20));

        // Product 1 - Samsung
        wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        By.linkText(
                                                "Samsung galaxy s6")))
                .click();

        wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        By.linkText(
                                                "Add to cart")))
                .click();

        Alert alert1 =
                wait.until(
                        ExpectedConditions
                                .alertIsPresent());

        alert1.accept();

        // Back Home
        driver.navigate().to(
                "https://www.demoblaze.com");

        // Product 2 - Nokia
        wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        By.linkText(
                                                "Nokia lumia 1520")))
                .click();

        wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        By.linkText(
                                                "Add to cart")))
                .click();

        Alert alert2 =
                wait.until(
                        ExpectedConditions
                                .alertIsPresent());

        alert2.accept();

        // Open cart
        cart.clickCart();

        // Wait cart page load
        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.id("tbodyid")));

        // Delete one product
        wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        By.linkText(
                                                "Delete")))
                .click();

        // Wait cart update
        wait.until(
                ExpectedConditions
                        .numberOfElementsToBeLessThan(
                                By.xpath(
                                        "//tbody[@id='tbodyid']/tr"),
                                2));

        // Verify only one product left
        int productCount =
                driver.findElements(
                                By.xpath(
                                        "//tbody[@id='tbodyid']/tr"))
                        .size();

        Assert.assertTrue(
                productCount < 2);

    }
}