package tests;

import listeners.TestListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import utils.ConfigReader;

import java.time.Duration;

@Listeners(TestListener.class)
public class BaseTest {

    public static WebDriver driver;

    ConfigReader config =
            new ConfigReader();

    @BeforeMethod
    public void setup() {

        driver =
                new ChromeDriver();

        driver.manage()
                .window()
                .maximize();

        driver.manage()
                .timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(
                                Integer.parseInt(
                                        config.getTimeout())));

        driver.get(
                config.getBaseUrl());
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}