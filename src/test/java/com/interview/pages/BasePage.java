package com.interview.pages;

import com.interview.driver.DriverFactory;
import com.interview.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BasePage {
    protected final WebDriver driver = DriverFactory.getDriver();

    protected void click(By locator) { WaitUtils.clickable(locator).click(); }

    protected void jsClick(By locator) {
        WebElement element = WaitUtils.visible(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected void type(By locator, String value) {
        WebElement element = WaitUtils.visible(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected String text(By locator) { return WaitUtils.visible(locator).getText().trim(); }
    protected boolean displayed(By locator) { return WaitUtils.visible(locator).isDisplayed(); }
}

