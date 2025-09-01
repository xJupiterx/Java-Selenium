package com.jupiter.base;
import org.testng.annotations.*;
import com.jupiter.utilities.webDrivers;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class baseTest {
    protected WebDriver driver;
    String url1 = "https://www.saucedemo.com/";
    String url2 = "https://www.w3schools.com/html/html_tables.asp";

    @BeforeClass
    public void setUp() {
        // Disable various Chrome popups
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false); // disable Chrome credential manager
        prefs.put("profile.password_manager_enabled", false); // disable "save password?"
        prefs.put("profile.default_content_setting_values.notifications", 2); // block notifications

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);

        // Navigate to the site
        driver.get(url2);
    }
    // @AfterClass
    // public void tearDown() {
    //     // Quit WebDriver
    //     webDrivers.quitDriver();
    // }
}
