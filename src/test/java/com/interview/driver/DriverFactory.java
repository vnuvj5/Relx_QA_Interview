package com.interview.driver;

import com.interview.config.ConfigManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

public final class DriverFactory {
    private static final Logger LOGGER = LoggerFactory.getLogger(DriverFactory.class);
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final String AD_BLOCKING_HOST_RULES =
            "--host-resolver-rules="
                    + "MAP *.doubleclick.net ^NOTFOUND, "
                    + "MAP *.googlesyndication.com ^NOTFOUND, "
                    + "MAP *.googletagservices.com ^NOTFOUND, "
                    + "MAP adservice.google.com ^NOTFOUND";

    private DriverFactory() { }

    public static void createDriver() {
        String browser = ConfigManager.get("browser").toLowerCase();
        boolean headless = ConfigManager.getBoolean("headless");
        String remoteUrl = ConfigManager.get("remote.url");
        WebDriver driver;
        LOGGER.info("Creating {} WebDriver (headless={}, remote={})",
                browser, headless, remoteUrl != null && !remoteUrl.isBlank());

        try {
            if ("chrome".equals(browser)) {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--disable-notifications", "--start-maximized");
                if (ConfigManager.getBoolean("block.ads")) {
                    options.addArguments(AD_BLOCKING_HOST_RULES);
                    LOGGER.debug("Chrome ad-host blocking is enabled");
                }
                if (headless) options.addArguments("--headless=new", "--window-size=1920,1080");
                if (remoteUrl != null && !remoteUrl.isBlank()) {
                    driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), options);
                } else {
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver(options);
                }
            } else if ("firefox".equals(browser)) {
                FirefoxOptions options = new FirefoxOptions();
                if (headless) options.addArguments("-headless");
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver(options);
            } else if ("edge".equals(browser)) {
                EdgeOptions options = new EdgeOptions();
                if (headless) options.addArguments("--headless=new");
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver(options);
            } else {
                throw new IllegalArgumentException("Unsupported browser: " + browser);
            }
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid remote.url", e);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(
                Duration.ofSeconds(ConfigManager.getInt("page.load.timeout.seconds")));
        if (!headless) driver.manage().window().maximize();
        DRIVER.set(driver);
        LOGGER.info("{} WebDriver created successfully", browser);
    }

    public static WebDriver getDriver() {
        if (DRIVER.get() == null) throw new IllegalStateException("WebDriver has not been created");
        return DRIVER.get();
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            LOGGER.info("Quitting WebDriver");
            driver.quit();
            DRIVER.remove();
            LOGGER.info("WebDriver quit successfully");
        } else {
            LOGGER.debug("No WebDriver instance exists to quit");
        }
    }
}
