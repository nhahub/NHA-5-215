package utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    public static void takeScreenshot(WebDriver driver, String testName) {
        byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

        Allure.addAttachment("Screenshot - " + testName, "image/png",
                new ByteArrayInputStream(bytes), "png");

        try {
            String time = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
            Path folder = Paths.get("screenshots");
            Files.createDirectories(folder);
            Files.write(folder.resolve(testName + "_" + time + ".png"), bytes);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}