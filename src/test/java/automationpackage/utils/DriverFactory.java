package automationpackage.utils;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver() {

        WebDriverManager.chromedriver().setup();

        // ---------- Chrome Options ----------
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        // ---------- Disable Password & Credential Popups ----------
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_leak_detection_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        // ---------- Create Driver ----------
        WebDriver localDriver = new ChromeDriver(options);

        // ---------- Implicit Wait ----------
        localDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        localDriver.manage().window().maximize();

        driver.set(localDriver);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        driver.get().quit();
        driver.remove();
    }
}
