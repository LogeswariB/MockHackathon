package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Click method
    public void click(By locator) {
        wait.until(
                        ExpectedConditions.elementToBeClickable(locator))
                .click();
    }

    // Type method
    public void type(By locator, String text) {
        wait.until(
                        ExpectedConditions.visibilityOfElementLocated(locator))
                .sendKeys(text);
    }

    // Get Text method
    public String getText(By locator) {
        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(locator))
                .getText();
    }
}