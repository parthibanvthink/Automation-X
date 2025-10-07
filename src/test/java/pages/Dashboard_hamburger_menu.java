package pages;

import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.hamburger_menu_Options.Inventory;
import utils.AppiumDriverFactory;
import utils.HelperUtilityMethods;
import utils.ScreenshotUtil;

import java.time.Duration;
import java.util.List;

public class Dashboard_hamburger_menu {

    private static final Logger logger = LogManager.getLogger("[Login]");
    private static final AppiumDriverFactory appiumDriverFactory = AppiumDriverFactory.getInstanceOfAppiumDriverFactory();
    private static final AppiumDriver driver = appiumDriverFactory.getDriver();
    private final HelperUtilityMethods helper = new HelperUtilityMethods(driver);
    private HelperUtilityMethods utility = new HelperUtilityMethods(driver);
    private final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
    private static final Logger log = LogManager.getLogger(UserLoginPage.class);

    public static final By MENU_ICON = By.xpath("//android.view.View[@content-desc=\"Inventory Key Indicators\"]/ancestor::android.widget.ScrollView[1]/parent::android.view.View/child::android.view.View/child::android.widget.ImageView[1]");
    public static final By MENU_View = By.xpath("//android.widget.ImageView[@content-desc=\"Dashboard\"]/parent::android.view.View");
    private static final String MENU_XPATH = "//android.view.View//android.widget.ImageView[@content-desc]";

    Inventory inventory = new Inventory();

    public void dashBoardMenu() {
        try {
            if (helper.isElementDisplayed(MENU_ICON)) {
                log.info("Menu Icon displayed in dashboard screen");
                helper.clickElementIfDisplayed(MENU_ICON, "Menu icon");
                log.info("Clicked 'Menu' Icon.");
                Thread.sleep(1000);

                if (helper.isElementDisplayed(MENU_View)) {
                    log.info("Menu view displayed with dashboard option selected as default");
                    log.info(" 'view' displayded.");
                    Thread.sleep(1000);
                } else {
                    ScreenshotUtil.takeScreenshot(driver, "Menu view not displayed");
                    log.warn("Menu view not displayed");
                }


            } else {
                ScreenshotUtil.takeScreenshot(driver, "Menu_Icon_not_displayed");
                log.warn("Menu Icon not displayed");
            }
        } catch (Exception e) {
            ScreenshotUtil.takeScreenshot(driver, "Menu Icon_error");
            log.error("Error checking... Menu Icon", e);
        }
    }

    public void printMenuElements() throws InterruptedException {
        List<WebElement> menuOptions = driver.findElements(By.xpath(MENU_XPATH));
        for (WebElement menuView : menuOptions) {
            String menuName = menuView.getAttribute("content-desc");

            if (menuName.equals("Dashboard")) {
                System.out.println("Automating Dashboard");
            } else if (menuName.equals("Chute Session")) {
                System.out.println("Automating Chute Session");
            } else if (menuName.equals("Inventory")) {
                menuView.click();
                System.err.println("Automating Inventory");
                Thread.sleep(2000);
                inventory.validateHomeScreen();
                driver.navigate().back();
                Thread.sleep(1000);
            } else if (menuName.equals("Health and Treatments Overview")) {
                System.out.println("Automating Health and Treatments Overview");
            } else if (menuName.equals("Feed")) {
                System.out.println("Automating Feed");
            } else if (menuName.equals("Tasks")) {
                System.out.println("Automating Tasks");
            } else if (menuName.equals("Area Monitoring")) {
                System.out.println("Automating Area Monitoring");
            } else if (menuName.equals("Counting Sessions")) {
                System.out.println("Automating Counting Sessions");
            } else if (menuName.equals("Transfers")) {
                System.out.println("Automating Transfers");
            } else if (menuName.equals("Notifications")) {
                System.out.println("Automating Notifications");
            } else if (menuName.equals("Manage Locations")) {
                System.out.println("Automating Manage Locations");
            } else if (menuName.equals("Manage Users")) {
                System.out.println("Automating Manage Users");
            } else if (menuName.equals("Data Management")) {
                System.out.println("Automating Data Management");
            } else if (menuName.equals("Settings")) {
                System.out.println("Automating Settings");
            } else {
                System.out.println("No automation defined for: " + menuName);
            }
        }
    }
}


