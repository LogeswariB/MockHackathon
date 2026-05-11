package listeners;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;
import tests.BaseTest;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener
        implements ITestListener {

    @Override
    public void onTestFailure(
            ITestResult result) {

        if (BaseTest.driver == null) {
            return;
        }

        String timeStamp =
                new SimpleDateFormat(
                        "yyyyMMdd_HHmmss")
                        .format(new Date());

        File screenshot =
                ((TakesScreenshot)
                        BaseTest.driver)
                        .getScreenshotAs(
                                OutputType.FILE);

        try {

            File folder =
                    new File(
                            "screenshots");

            if (!folder.exists()) {
                folder.mkdir();
            }

            FileUtils.copyFile(
                    screenshot,
                    new File(
                            "screenshots/"
                                    + result.getName()
                                    + "_"
                                    + timeStamp
                                    + ".png"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}