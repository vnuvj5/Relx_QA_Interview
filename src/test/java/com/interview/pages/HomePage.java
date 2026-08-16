package com.interview.pages;

import com.interview.config.ConfigManager;
import com.interview.utils.WaitUtils;
import org.openqa.selenium.By;

public class HomePage extends BasePage {
    private final By logo = By.cssSelector("img[alt='Website for automation practice']");
    private final By signupLogin = By.cssSelector("a[href='/login']");
    private final By products = By.cssSelector("a[href='/products']");
    private final By loggedInAs = By.xpath("//a[contains(.,'Logged in as')]");

    public void open() {
        driver.get(ConfigManager.get("base.url"));
        WaitUtils.pageReady();
    }

    public boolean isLoaded() { return displayed(logo); }
    public void goToLogin() { click(signupLogin); }
    public void goToProducts() { click(products); }
    public String loggedInUserText() { return text(loggedInAs); }
}

