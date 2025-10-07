package utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.Main;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

public class AppiumDriverFactory {
    private static AppiumDriverFactory instanceOfAppiumDriverFactory = null;
    private static final String localUrl = ConfigFileReader.getConfigPropertyVal("localUrl");
    private static final String apkPath = ConfigFileReader.getConfigPropertyVal("apkPath");
    private static final String deviceName = ConfigFileReader.getConfigPropertyVal("deviceName");
    private final AppiumDriver driver;
    private static final Logger logger = LogManager.getLogger(Main.class);

    public AppiumDriverFactory() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(deviceName)
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setApp(apkPath);
        options.setAutoGrantPermissions(true);


        try {
            driver = new AndroidDriver(
                    new URL(localUrl), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        logger.info("===== HerdX Mobile Automation Started =====)");
        System.err.println("===== HerdX Mobile Automation Started =====)");
        driver.manage().timeouts().implicitlyWait(6000, TimeUnit.MILLISECONDS);

    }

    public static AppiumDriverFactory getInstanceOfAppiumDriverFactory() {
        if (instanceOfAppiumDriverFactory == null)
            instanceOfAppiumDriverFactory = new AppiumDriverFactory();

        return instanceOfAppiumDriverFactory;
    }




    public AppiumDriver getDriver() {
        return driver;
    }
}
