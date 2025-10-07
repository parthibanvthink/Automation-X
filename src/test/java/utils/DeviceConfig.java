package utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

import java.util.HashMap;
import java.util.Map;

public class DeviceConfig {

    private AppiumDriver driver;

    public DeviceConfig(AppiumDriver driver) {
        this.driver = driver;
    }

    public static Map<String, By> FIELD_ENABLEMENT_PERMISSION_MAP = new HashMap<>();

    static {
        FIELD_ENABLEMENT_PERMISSION_MAP.put("12", By.xpath("//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_allow_button']"));
        FIELD_ENABLEMENT_PERMISSION_MAP.put("14", By.xpath("//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_allow_all_button']"));
    }


    public static final Map<String, By> PrePostPhotoCaptureButtonMap = new HashMap<>();

    static {
        PrePostPhotoCaptureButtonMap.put("12", By.xpath("//android.widget.ImageButton[@resource-id='com.sec.android.app.camera:id/normal_center_button']"));
        PrePostPhotoCaptureButtonMap.put("14", By.xpath(" //android.widget.ImageView[@content-desc=\"Take pictures\"]"));
    }


    public static final Map<String, By> PrePostPhoto_CaptureOKMap = new HashMap<>();

    static {
        PrePostPhoto_CaptureOKMap.put("12", By.xpath("//android.widget.Button[@content-desc=\"OK\"]"));
        PrePostPhoto_CaptureOKMap.put("14", By.xpath("//android.widget.TextView[@resource-id=\"com.sec.android.app.camera:id/done_button\"]"));
    }

    public static final Map<String, By> PrePostPhoto_Upload_FirstImageMap = new HashMap<>();

    static {
        PrePostPhoto_Upload_FirstImageMap.put("12", By.xpath("(//android.widget.FrameLayout[@content-desc=\"Button\"])[1]"));
        PrePostPhoto_Upload_FirstImageMap.put("14", By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[5]/android.view.View[1]/android.view.View[2]/android.view.View"));
    }

    public static final Map<String, By> NoPhotoInGallery = new HashMap<>();

    static {
        NoPhotoInGallery.put("12", By.xpath("//android.widget.RelativeLayout[@resource-id=\"com.sec.android.gallery3d:id/no_item_view_container\"]"));
        NoPhotoInGallery.put("14", By.xpath("//android.widget.TextView[@resource-id=\\\"com.google.android.providers.media.module:id/empty_text_view\\\"]"));
    }

    public static final Map<String, By> PrePostPhoto_Upload_PicturetabSelectionMap = new HashMap<>();

    static {
        PrePostPhoto_Upload_PicturetabSelectionMap.put("12", By.xpath("//android.widget.LinearLayout[@content-desc=\"Pictures, Tab 1 of 2.\"]"));
        PrePostPhoto_Upload_PicturetabSelectionMap.put("14", By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[5]/android.view.View[1]/android.view.View[2]/android.view.View"));
    }

    public By getPermission() {
        return FIELD_ENABLEMENT_PERMISSION_MAP.get(getOSVersion());
    }

    public By getcapture() {
        return PrePostPhotoCaptureButtonMap.get(getOSVersion());
    }

    public By getcapture_OK() {
        return PrePostPhoto_CaptureOKMap.get(getOSVersion());
    }

    public By getgalleryImageUpload() {
        return PrePostPhoto_Upload_FirstImageMap.get(getOSVersion());
    }

    public By getPictureTabSwitch() {
        return PrePostPhoto_Upload_PicturetabSelectionMap.get(getOSVersion());
    }

    public By NoPhotoInGallery() {
        return NoPhotoInGallery.get(getOSVersion());
    }

    public String getOSVersion() {
        String osVersion = "13";
        try {
            osVersion = driver.getCapabilities().getCapability("platformVersion").toString();
            System.out.println("Device OS Version: " + osVersion);
        } catch (Exception e) {
            System.out.println("Error retrieving OS version: " + e.getMessage());
        }
        return osVersion;
    }

}



