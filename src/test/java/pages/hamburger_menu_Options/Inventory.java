package pages.hamburger_menu_Options;

import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.UserLoginPage;
import utils.AppiumDriverFactory;
import utils.HelperUtilityMethods;
import utils.ScreenshotUtil;

import java.time.Duration;

public class Inventory {

    private static final Logger log = LogManager.getLogger(Inventory.class);

    private final AppiumDriverFactory appiumDriverFactory = AppiumDriverFactory.getInstanceOfAppiumDriverFactory();
    private final AppiumDriver driver = appiumDriverFactory.getDriver();
    private final HelperUtilityMethods helper = new HelperUtilityMethods(driver);
    private final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));

    public static final By LOGIN_SCREEN = By.xpath("//android.view.View[@content-desc=\"Log In\"]");
    public static final By USERNAME_INPUT_FIELD = By.xpath("(//android.view.View[@content-desc='Email']/following-sibling::android.widget.EditText)[1]");
    public static final By PASSWORD_INPUT_FIELD = By.xpath("(//android.view.View[@content-desc='Email']/following-sibling::android.widget.EditText)[2]");
    public static final By LOGIN_BUTTON = By.xpath("//android.widget.Button[@content-desc=\"Log In\"]");
    public static final By INVENTORY_LABEL = By.xpath("//android.view.View[@content-desc=\"Inventory\"]");

    public Inventory() {}

    public void validateHomeScreen() {
        try {
            log.info("Waiting for loading spinner to disappear...");
//            waitForLoaderToDisappear();

            log.info("Waiting for Inventory screen to be visible...");
            wait.until(ExpectedConditions.visibilityOfElementLocated(INVENTORY_LABEL));

            log.info("Inventory screen loaded successfully.");
        } catch (Exception e) {
            log.error("Failed to load the Inventory screen: ", e);
            ScreenshotUtil.takeScreenshot1(driver, "InventoryScreenLoad_Failure");
            throw new RuntimeException("Inventory screen loading failed.", e);
        }
    }

    // Wait for loader spinner to disappear
    public void waitForLoaderToDisappear() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(20));

        shortWait.until(driver -> {
            String pageSource1 = driver.getPageSource();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            String pageSource2 = driver.getPageSource();
            return pageSource1.equals(pageSource2);
        });
    }
}
