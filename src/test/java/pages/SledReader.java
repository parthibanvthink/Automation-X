//package pages;
//
//import io.appium.java_client.AppiumDriver;
//import io.appium.java_client.android.AndroidDriver;
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import utils.AppiumDriverFactory;
//import utils.HelperUtilityMethods;
//import utils.ScreenshotUtil;
//
//import java.time.Duration;
//
//import static utils.HelperUtilityMethods.driver;
//
//public class SledReader {
//
//    private static final AppiumDriverFactory appiumDriverFactory = AppiumDriverFactory.getInstanceOfAppiumDriverFactory();
//    private static final AppiumDriver driver = appiumDriverFactory.getDriver();
//    private static final HelperUtilityMethods helper = new HelperUtilityMethods(driver);
//    private static final Logger log = LogManager.getLogger(UserLoginPage.class);
//
//    public static final By SLED_READER = By.xpath("((//android.view.View)[7]//android.widget.ImageView)[3]");
//    public static final By AVAILABLE_SLED_READERS_POPUP = By.xpath("//android.view.View[@content-desc=\"Available Sled Readers\"]");
//    public static final By NO_AVAILABLE_SLED_READERS = By.xpath("//android.view.View[@content-desc=\"No Available Readers\"]");
//    public static final By UR_D6AD = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[5]/android.view.View/android.widget.ImageView/android.view.View");
//
//    BluetoothUtils bluetooth = new BluetoothUtils();
//
//
//    public static void checkSledReaders() {
//        try {
//            if (!helper.isElementDisplayed(SLED_READER)) {
//                ScreenshotUtil.takeScreenshot(driver, "sled_readers_not_displayed");
//                log.warn("⚠ Sled Readers element not displayed. Screenshot captured.");
//                return;
//            }
//            helper.clickElementIfDisplayed(SLED_READER, "Sled Readers");
//            log.info("Clicked on Sled Readers successfully.");
//
//
//            if (helper.isElementDisplayed(AVAILABLE_SLED_READERS_POPUP)) {
//                log.info("App successfully launched and login screen displayed");
//
//                if (helper.isElementDisplayed(NO_AVAILABLE_SLED_READERS)) {
//                    BluetoothUtils.ensureBluetoothOn((AndroidDriver) driver);
//                    log.info("");
//                }
//                if (helper.isElementDisplayed(UR_D6AD)){
//                    helper.clickElementIfDisplayed(UR_D6AD, "URD6AD Clicked");
//
//
//                }
//
//
//            } else {
//                ScreenshotUtil.takeScreenshot(driver, "Login_screen_not_displayed");
//                log.warn("App not launched and login screen not displayed");
//            }
//
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//            try {
//                WebElement popup = wait.until(
//                        ExpectedConditions.visibilityOfElementLocated(AVAILABLE_SLED_READERS_POPUP)
//                );
//                String text = popup.getText();
//                log.info("Text of the element: " + text);
//            } catch (Exception e) {
//                ScreenshotUtil.takeScreenshot(driver, "available_sled_readers_not_displayed");
//                log.warn("⚠ AVAILABLE_SLED_READERS_POPUP not displayed. Screenshot captured.");
//            }
//
//        } catch (Exception e) {
//            ScreenshotUtil.takeScreenshot(driver, "sled_readers_check_error");
//            log.error("Error while checking or clicking Sled Readers element.", e);
//        }
//    }
//
//}


package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.AppiumDriverFactory;
import utils.HelperUtilityMethods;
import utils.ScreenshotUtil;

import java.time.Duration;

public class SledReader {

    private static final AppiumDriverFactory appiumDriverFactory = AppiumDriverFactory.getInstanceOfAppiumDriverFactory();
    private static final AppiumDriver driver = appiumDriverFactory.getDriver();
    private static final HelperUtilityMethods helper = new HelperUtilityMethods(driver);
    private static final Logger log = LogManager.getLogger(SledReader.class);

    public static final By SLED_READER = By.xpath("((//android.view.View)[7]//android.widget.ImageView)[3]");
    public static final By AVAILABLE_SLED_READERS_POPUP = By.xpath("//android.view.View[@content-desc='Available Sled Readers']");
    public static final By NO_AVAILABLE_SLED_READERS = By.xpath("//android.view.View[@content-desc='No Available Readers']");
    public static final By UR_D6AD = By.xpath("//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[5]/android.view.View/android.widget.ImageView/android.view.View");

    public static final By UR_D6AD_TEXT = By.xpath(
            "((//android.view.View[@content-desc='Available Sled Readers']/following-sibling::android.view.View)[4]//android.view.View)[3]"
    );

    BluetoothUtils bluetooth = new BluetoothUtils();

    public static void checkSledReaders() {
        try {

            if (!helper.isElementDisplayed(SLED_READER)) {
                ScreenshotUtil.takeScreenshot(driver, "sled_readers_not_displayed");
                log.warn("⚠ Sled Readers element not displayed. Screenshot captured.");
                return;
            }

            helper.clickElementIfDisplayed(SLED_READER, "Sled Readers");
            log.info("Clicked on Sled Readers successfully.");

            if (helper.isElementDisplayed(AVAILABLE_SLED_READERS_POPUP)) {
                log.info("AVAILABLE_SLED_READERS_POPUP is displayed.");

                if (helper.isElementDisplayed(NO_AVAILABLE_SLED_READERS)) {
                    BluetoothUtils.ensureBluetoothOn((AndroidDriver) driver);
                    log.info("Bluetooth ensured ON.");
                    Thread.sleep(20000);
                }

                if (helper.isElementDisplayed(UR_D6AD)) {
                    helper.clickElementIfDisplayed(UR_D6AD, "UR_D6AD Clicked");
                    log.info("Clicked on UR_D6AD successfully.");

                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                    try {
                        WebElement element = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(UR_D6AD_TEXT)
                        );

                        String text = element.getText();
                        String contentDesc = element.getAttribute("content-desc");
                        System.err.println(contentDesc);
                        log.info("Text of UR_D6AD element: " + text);
                        log.info("Content-desc of UR_D6AD element: " + contentDesc);

                    } catch (Exception e) {
                        ScreenshotUtil.takeScreenshot(driver, "urd6ad_text_not_found");
                        log.warn("⚠ UR_D6AD text element not found.", e);
                    }
                }

            } else {
                ScreenshotUtil.takeScreenshot(driver, "available_sled_readers_not_displayed");
                log.warn("⚠ AVAILABLE_SLED_READERS_POPUP not displayed. Screenshot captured.");
            }

        } catch (Exception e) {
            ScreenshotUtil.takeScreenshot(driver, "sled_readers_check_error");
            log.error("Error while checking or clicking Sled Readers element.", e);
        }
    }
}

 