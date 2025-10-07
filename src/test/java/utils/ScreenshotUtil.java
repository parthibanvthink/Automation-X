package utils;

import com.cucumber.listener.Reporter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;


public class ScreenshotUtil {
//    private static final Logger logger = LogManager.getLogger(ScreenshotUtil.class);
    public static String takeScreenshot(WebDriver driver, String screenshotName) {
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String sanitizedScreenshotName = sanitizeFileName(screenshotName);

        String image_name = sanitizedScreenshotName + ".png";
        String destination = "target/cucumber-reports//" + image_name;
        File finalDestination = new File(destination);
        System.out.println(destination);
        File dir = finalDestination.getParentFile();
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try {
            FileHandler.copy(source, finalDestination);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return image_name;
    }

    public static String takeScreenshot1(WebDriver driver, String screenshotName) {
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String sanitizedScreenshotName = sanitizeFileName(screenshotName);
        String imageName = sanitizedScreenshotName + ".png";
        String destination = "target/cucumber-reports/screenshots/" + imageName;
        File finalDestination = new File(destination);
        System.out.println(destination);
        File dir = finalDestination.getParentFile();
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try {
            FileHandler.copy(source, finalDestination);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println(imageName);

        try {
            Reporter.addScreenCaptureFromPath("screenshots/" + imageName);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return sanitizedScreenshotName;
    }

    private static String sanitizeFileName(String fileName) {
        return fileName.replaceAll("[\\\\/:*?\"<>|]", "_");
    }
}

