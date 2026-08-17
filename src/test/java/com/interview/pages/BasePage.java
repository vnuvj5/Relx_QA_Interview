package com.interview.pages;

import com.interview.driver.DriverFactory;
import com.interview.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BasePage {
    protected final WebDriver driver = DriverFactory.getDriver();
    protected final Logger logger = LoggerFactory.getLogger(getClass());

    protected void click(By locator) {
        logger.trace("Clicking element located by {}", locator);
        WaitUtils.clickable(locator).click();
    }

    protected void jsClick(By locator) {
        logger.trace("Clicking element with JavaScript using locator {}", locator);
        WebElement element = WaitUtils.visible(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected void type(By locator, String value) {
        logger.trace("Entering text into element located by {}", locator);
        WebElement element = WaitUtils.visible(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected String text(By locator) {
        logger.trace("Reading text from element located by {}", locator);
        return WaitUtils.visible(locator).getText().trim();
    }

    protected boolean displayed(By locator) {
        logger.trace("Checking visibility of element located by {}", locator);
        return WaitUtils.visible(locator).isDisplayed();
    }
}

