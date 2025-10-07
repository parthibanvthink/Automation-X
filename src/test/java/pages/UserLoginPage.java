package pages;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.AppiumDriverFactory;
import utils.HelperUtilityMethods;
import utils.ScreenshotUtil;
import java.io.IOException;
import java.time.Duration;

public class UserLoginPage {

    private static final Logger logger = LogManager.getLogger("[Login]");
    private final AppiumDriverFactory appiumDriverFactory = AppiumDriverFactory.getInstanceOfAppiumDriverFactory();
    private final AppiumDriver driver = appiumDriverFactory.getDriver();
    private final HelperUtilityMethods helper = new HelperUtilityMethods(driver);
    private final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
    private static final Logger log = LogManager.getLogger(UserLoginPage.class);

    public static final By LOGIN_SCREEN = By.xpath("//android.view.View[@content-desc=\"Log In\"]");
    public static final By USERNAME_INPUT_FIELD = By.xpath("(//android.view.View[@content-desc='Email']/following-sibling::android.widget.EditText)[1]");
    public static final By PASSWORD_INPUT_FIELD = By.xpath("(//android.view.View[@content-desc='Email']/following-sibling::android.widget.EditText)[2]");
    public static final By LOGIN_BUTTON = By.xpath("//android.widget.Button[@content-desc=\"Log In\"]");
    public static final By HOME_SCREEN_LABEL = By.xpath("//android.view.View[@content-desc=\"Inventory Key Indicators\"]");


    public UserLoginPage() {

    }

    public void checkLoginScreen() {
        try {
            if (helper.isElementDisplayed(LOGIN_SCREEN)) {
                log.info("App successfully launched and login screen displayed");
            } else {
                ScreenshotUtil.takeScreenshot(driver, "Login_screen_not_displayed");
                log.warn("App not launched and login screen not displayed");
            }
        } catch (Exception e) {
            ScreenshotUtil.takeScreenshot(driver, "splash_screen_error");
            log.error("Error checking login screen.", e);
        }
    }


    public boolean InvalidLoginCredential_Jason() {
        try {

            String jsonData = helper.readSheetData("Credentials");

            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode arrayNode = objectMapper.readTree(jsonData);

            for (JsonNode node : arrayNode) {
                String username = node.get("UserName").asText();
                String password = node.get("Password").asText();
                String invalidusername = node.get("InvalideUserName").asText();
                String invalidpassword = node.get("InvalidePassword").asText();

                if (username.isEmpty() || password.isEmpty() || invalidusername.isEmpty() || invalidpassword.isEmpty()) {

                    System.out.println("There is no username and password displayeded");
                }

                this.loginNegative(username + "," + password, invalidusername + "," + invalidpassword);

                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            ScreenshotUtil.takeScreenshot1(driver, "Login Screen not displayed.");
        }
        return false;
    }
    public void loginNegative(String userPassPair1, String userPassPair2) throws IOException {

        log.info("Starting negative login scenario...");

        String[] credentials1 = userPassPair1.split(",");
        String[] credentials2 = userPassPair2.split(",");

        if (credentials1.length != 2 || credentials2.length != 2) {
            log.error("Invalid input format. Each input must contain one username and one password separated by a comma.");
            throw new IllegalArgumentException("Each input must contain one username and one password, separated by a comma.");
        }

        String username1 = credentials1[0].trim();
        String password1 = credentials1[1].trim();
        String username2 = credentials2[0].trim();
        String password2 = credentials2[1].trim();

        try {

            performLogin(username2, password1);


            wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME_INPUT_FIELD));
            if (helper.isElementDisplayed(USERNAME_INPUT_FIELD)) {
                log.info("Username input field is visible. Proceeding with incorrect password scenario.");
                performLogin(username1, password2);

            }
        } catch (Exception e) {
            log.error("An error occurred during negative login scenario: ", e);
            ScreenshotUtil.takeScreenshot1(driver, "Login_Failure_Scenario");
        }
    }
    private void performLogin(String username, String password) {
        try {
            log.info("Attempting login with username: '{}'", username);

            helper.sendTextIfDisplayed(USERNAME_INPUT_FIELD, username, "Username");
            log.info("Entered username: '{}'", username);

            wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_INPUT_FIELD));
            helper.sendTextIfDisplayed(PASSWORD_INPUT_FIELD, password, "Password");
            log.info("Entered password for username: '{}'", username);

            helper.clickElementIfDisplayed(LOGIN_BUTTON, "Login Button");
            log.info("Clicked 'Login' button.");
            Thread.sleep(1000);

            if (helper.isElementDisplayed(LOGIN_SCREEN)) {
                log.info("App successfully launched and login screen displayed");
                verifyErrorMessage();
            } else {
                ScreenshotUtil.takeScreenshot(driver, "Login_screen_not_displayed");
                log.warn("App not launched and login screen not displayed");
            }


        } catch (Exception e) {
            log.error("An error occurred during login process for username '{}': ", username, e);
            throw new RuntimeException("Login process failed for username: " + username, e);
        }
    }
    public void verifyErrorMessage() {
        try {
            String message = driver.findElement(By.xpath("//android.view.View[@content-desc='Invalid email or password. Please check and try again!.']")).getAttribute("content-desc");

            if ("Invalid email or password. Please check and try again!.".equals(message)) {
                log.info("Test Passed: Error message displayed correctly." + message);
            } else {
                log.error("Test Failed: Unexpected message - " + message);
                ScreenshotUtil.takeScreenshot(driver, "error_message_mismatch");
            }
        } catch (Exception e) {
            log.error("Error while checking error message.", e);
            ScreenshotUtil.takeScreenshot(driver, "error_message_exception");
        }
    }

    public void enterCredentials(String username, String password) {
        helper.sendTextIfDisplayed(USERNAME_INPUT_FIELD, username, "Username");
        helper.sendTextIfDisplayed(PASSWORD_INPUT_FIELD, password, "Password");
        helper.clickElementIfDisplayed(LOGIN_BUTTON, "Login Button");
    }
    public boolean  LoginCredential_Json() {
        try {

            logger.info("Welcome to login screen!..");
            String jsonData = helper.readSheetData("Credentials");

            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode arrayNode = objectMapper.readTree(jsonData);

            for (JsonNode node : arrayNode) {
                String username = node.get("UserName").asText();
                String password = node.get("Password").asText();

                if (username.isEmpty() || password.isEmpty()) {
                    System.out.println("There is no user name and password is displayeded");

                }
                this.enterCredentials(username, password);

                return true;
            }
        } catch (Exception e) {

            e.printStackTrace();
            ScreenshotUtil.takeScreenshot1(driver, "Login Screen not displayed.");

        }

        return false;
    }

    public void ticketListPageRedirection() {
        try {
            log.info("Waiting for loading spinner to disappear...");
            waitForLoaderToDisappear();

            log.info("Waiting for ticket list screen to be visible...");
            wait.until(ExpectedConditions.visibilityOfElementLocated(HOME_SCREEN_LABEL));

            log.info("Ticket list screen loaded successfully.");
            Thread.sleep(2000);

        } catch (Exception e) {
            log.error("Failed to load the Ticket list screen: ", e);
            ScreenshotUtil.takeScreenshot1(driver, "ticketListPageRedirection_Failure");
            throw new RuntimeException("Ticket list page redirection failed.", e);
        }
    }

    public void waitForLoaderToDisappear() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(driver -> {

            String pageSource1 = driver.getPageSource();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            String pageSource2 = driver.getPageSource();
            return pageSource1.equals(pageSource2);
        });
    }


}


