package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

import java.time.Duration;

public class ProductTest extends BaseTest {

    @Test
    public void phonesCategoryTest() {

        HomePage home =
                new HomePage(driver);

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        // Click Phones
        home.clickPhones();

        // Verify phone product shown
        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.linkText(
                                        "Samsung galaxy s6")));

        Assert.assertTrue(
                driver.findElement(
                                By.linkText(
                                        "Samsung galaxy s6"))
                        .isDisplayed());
    }


    @Test
    public void laptopsCategoryTest() {

        HomePage home =
                new HomePage(driver);

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        // Click Laptops
        home.clickLaptops();

        // Verify laptop product shown
        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.linkText(
                                        "Sony vaio i5")));

        Assert.assertTrue(
                driver.findElement(
                                By.linkText(
                                        "Sony vaio i5"))
                        .isDisplayed());
    }


    @Test
    public void productDetailsTest() {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        // Wait for product
        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.linkText(
                                        "Samsung galaxy s6")));

        // Click Product
        driver.findElement(
                        By.linkText(
                                "Samsung galaxy s6"))
                .click();

        // Verify Product Name
        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.className(
                                        "name")));

        String productName =
                driver.findElement(
                                By.className(
                                        "name"))
                        .getText();

        Assert.assertTrue(
                productName.contains(
                        "Samsung galaxy s6"));

        // Verify Price
        Assert.assertTrue(
                driver.findElement(
                                By.className(
                                        "price-container"))
                        .isDisplayed());

        // Verify Description
        Assert.assertTrue(
                driver.findElement(
                                By.id(
                                        "more-information"))
                        .isDisplayed());
    }


    @Test
    public void homeReloadTest() {

        HomePage home =
                new HomePage(driver);

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        // Click Laptops
        home.clickLaptops();

        // Wait laptop product load
        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.linkText(
                                        "Sony vaio i5")));

        // Click Home
        home.clickHome();

        // Wait full products reload
        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.linkText(
                                        "Samsung galaxy s6")));

        // Verify product visible
        Assert.assertTrue(
                driver.findElement(
                                By.linkText(
                                        "Samsung galaxy s6"))
                        .isDisplayed());
    }
}