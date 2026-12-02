package edu.fgcu.cen4072;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

abstract class BrowserTest {
    WebDriver driver;
    SauceDemo app;

    @BeforeMethod
    public void startBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1360,900");
        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
            options.addArguments("--headless=new");
        }
        if (Boolean.getBoolean("containerMode")) {
            options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        }
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        String chromeBinary = System.getProperty("chromeBinary");
        if (chromeBinary != null && !chromeBinary.isBlank()) {
            options.setBinary(chromeBinary);
        }

        String proxyUrl = System.getProperty("browserProxy");
        if (proxyUrl != null && !proxyUrl.isBlank()) {
            options.addArguments("--proxy-server=" + proxyUrl);
        }

        driver = new ChromeDriver(options);
        app = new SauceDemo(driver);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(25));
        driver.get(System.getProperty("baseUrl", "https://www.saucedemo.com/"));
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult result) {
        if (driver == null) return;
        try {
            if (!result.isSuccess() && driver instanceof TakesScreenshot camera) {
                Path folder = Path.of("target", "failure-screenshots");
                Files.createDirectories(folder);
                Files.write(folder.resolve(getClass().getSimpleName() + "-"
                        + result.getMethod().getMethodName() + ".png"), camera.getScreenshotAs(OutputType.BYTES));
            }
        } catch (IOException | RuntimeException e) {
            Reporter.log("Could not save diagnostic screenshot: " + e.getMessage());
        } finally {
            driver.quit();
            driver = null;
        }
    }

    void cartWith(String... items) {
        app.login();
        for (String item : items) app.addFromInventory(item);
        app.openCart();
    }

    void informationWith(String... items) {
        cartWith(items);
        app.startCheckout();
    }

    void overviewWith(String... items) {
        informationWith(items);
        app.submitValidInformation();
    }
}
