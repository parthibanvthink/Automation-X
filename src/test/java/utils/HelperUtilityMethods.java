package utils;

import ExcelReader.ExcelReader;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class HelperUtilityMethods {

    public static AppiumDriver driver;
    public HelperUtilityMethods(AppiumDriver driver) {
        this.driver = driver;
    }

    public void sendTextIfDisplayed(By locator, String text, String fieldName) {
        try {
            WebElement element = driver.findElement(locator);
            if (element.isDisplayed()) {
                Thread.sleep(500);
                element.click();
                element.clear();
                Thread.sleep(500);
                element.sendKeys(text);
                System.out.println(fieldName + "is been entered.");

            }
        } catch (Exception e) {
            System.out.println(fieldName + " field not displayed.");
            ScreenshotUtil.takeScreenshot1(driver, fieldName + " field not displayed.");
        }
    }

    public void clickElementIfDisplayed(By locator, String elementName) {
        try {
            WebElement element = driver.findElement(locator);
            if (element.isDisplayed()) {
                Thread.sleep(1000);
                element.click();
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            ScreenshotUtil.takeScreenshot1(driver, elementName + ": Button is not Clicked");
        }
    }

    public static boolean isElementDisplayed(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            return element.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }


    public String readSheetData(String sheetName) throws IOException {
        ExcelReader excel = new ExcelReader("src/test/ExcelUploadFolder/HerdX.xlsx");
        String data = excel.getSheetData(sheetName);
        System.out.println("excel " + data);
        excel.closeWorkbook();
        return data;
    }

    public List<Map<String, String>> parseExcelData(String excelData) {
        List<Map<String, String>> data = new ArrayList<>();

        // Split into individual entries
        String[] entries = excelData.split("\\}, \\{");

        for (String entry : entries) {
            Map<String, String> map = new HashMap<>();

            String[] fields = entry.split(",");
            for (String field : fields) {
                String[] keyValue = field.split(":");
                if (keyValue.length == 2) {
                    map.put(keyValue[0].trim(), keyValue[1].trim());
                }
            }

            data.add(map);
        }

        return data;
    }


}