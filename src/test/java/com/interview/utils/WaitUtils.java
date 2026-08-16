package com.interview.utils;

import com.interview.config.ConfigManager;
import com.interview.driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class WaitUtils {
    private WaitUtils() { }

    private static WebDriverWait waitInstance() {
        return new WebDriverWait(DriverFactory.getDriver(),
                Duration.ofSeconds(ConfigManager.getInt("explicit.wait.seconds")));
    }

    public static WebElement visible(By locator) {
        return waitInstance().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement clickable(By locator) {
        return waitInstance().until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static boolean urlContains(String value) {
        return waitInstance().until(ExpectedConditions.urlContains(value));
    }

    public static void pageReady() {
        waitInstance().until(driver -> "complete".equals(
                ((JavascriptExecutor) driver).executeScript("return document.readyState")));
    }
}

