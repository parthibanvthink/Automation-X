package pages;



import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BluetoothUtils {

    public static boolean isBluetoothOn() {
        String command = "adb shell settings get global bluetooth_on";
        try {
            Process process = Runtime.getRuntime().exec(command);
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String output = reader.readLine();
            reader.close();
            return output != null && output.trim().equals("1");
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false; // default if error
    }

    public static void toggleBluetooth(boolean turnOn) {
        String command = turnOn
                ? "adb shell am start -a android.bluetooth.adapter.action.REQUEST_ENABLE"
                : "adb shell am start -a android.bluetooth.adapter.action.REQUEST_DISABLE";
        try {
            Runtime.getRuntime().exec(command);
            Thread.sleep(2000); // wait for the toggle to take effect
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void ensureBluetoothOff(WebDriver driver) {
        if (isBluetoothOn()) {
            System.out.println("Bluetooth is ON. Turning it OFF...");
            toggleBluetooth(false);

        } else {
            System.out.println("Bluetooth already OFF. Skipping toggle.");
        }
    }

    public static void ensureBluetoothOn(AndroidDriver driver) {
        if (!isBluetoothOn()) {
            System.out.println("Bluetooth is OFF. Turning it ON...");
            toggleBluetooth(true);
            try {
                // Check if the popup "Allow" button is present
                WebElement allowBtn = driver.findElement(By.xpath("//*[@text='Allow']"));
                allowBtn.click();
                System.out.println("Popup appeared and 'Allow' clicked");
            } catch (Exception e) {
                // Popup not present, ignore
                System.out.println("Popup not present, continuing...");
            }
        } else {
            System.out.println("Bluetooth already ON. Skipping toggle.");
        }
    }

}