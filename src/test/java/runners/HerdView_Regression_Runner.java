package runners;

import java.io.File;
import java.io.IOException;

import io.appium.java_client.AppiumDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.cucumber.listener.Reporter;
import utils.AppiumDriverFactory;
import utils.ConfigFileReader;
import cucumber.api.CucumberOptions;
import cucumber.api.testng.CucumberFeatureWrapper;
import cucumber.api.testng.TestNGCucumberRunner;



@CucumberOptions(
        features = "src/test/resources/Feature",
        glue = {"Steps"},
        tags = {"@Regression"},
        format = {
                "pretty",
                "html:target/cucumber-reports/cucumber-pretty",
                "json:target/cucumber-reports/RegressionTestReport.json",
                "rerun:target/cucumber-reports/rerun.txt"
        }, plugin = {"json:target/cucumber-reports/RegressionTestReport.json",
        "com.cucumber.listener.ExtentCucumberFormatter:target/cucumber-reports/Regression-report.html"})

public class HerdView_Regression_Runner {

    private TestNGCucumberRunner testNGCucumberRunner;

    @BeforeClass(alwaysRun = true)
    public void setUpClass() throws Exception {
        testNGCucumberRunner = new TestNGCucumberRunner(this.getClass());
    }

    @Test(groups = "cucumber", description = "Runs Cucumber Feature for Smoke", dataProvider = "features")
    public void feature(CucumberFeatureWrapper cucumberFeature) {
        testNGCucumberRunner.runCucumber(cucumberFeature.getCucumberFeature());
    }

    @DataProvider
    public Object[][] features() {
        return testNGCucumberRunner.provideFeatures();
    }

    @AfterClass(alwaysRun = true)
    public void tearDownClass() throws IOException {
        Reporter.loadXMLConfig(new File(ConfigFileReader.getConfigPropertyVal("reportConfigPath")));
        AppiumDriverFactory appiumDriverFactory = AppiumDriverFactory.getInstanceOfAppiumDriverFactory();
        AppiumDriver driver = appiumDriverFactory.getDriver();

        String osVersion = driver.getCapabilities().getCapability("platformVersion").toString();
        String platformName = driver.getCapabilities().getCapability("platformName").toString();
        String deviceId = driver.getCapabilities().getCapability("deviceName").toString();
        String manufacturer = driver.getCapabilities().getCapability("deviceManufacturer").toString();
        String model = driver.getCapabilities().getCapability("deviceModel").toString();
        Reporter.addStepLog("POC");
        Reporter.setSystemInfo("User Name", "Vignesh");
        Reporter.setSystemInfo("Application Name", "HerdView");
        Reporter.setSystemInfo("Environment", "N/A");
        Reporter.setSystemInfo("Device Name", platformName);
        Reporter.setSystemInfo("OS Version", osVersion);
        Reporter.setSystemInfo("Device ID", deviceId);
        Reporter.setSystemInfo("Device Brand", manufacturer);
        Reporter.setSystemInfo("Model Name", model);
        testNGCucumberRunner.finish();
    }
}
