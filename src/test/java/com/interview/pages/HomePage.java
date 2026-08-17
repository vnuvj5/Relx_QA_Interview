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
        logger.debug("Opening the application home page");
        driver.get(ConfigManager.get("base.url"));
        WaitUtils.pageReady();
        logger.debug("Application home page navigation completed");
    }

    public boolean isLoaded() {
        logger.debug("Checking whether the home page is loaded");
        return displayed(logo);
    }

    public void goToLogin() {
        logger.debug("Opening the login page from the home page");
        click(signupLogin);
    }

    public void goToProducts() {
        logger.debug("Opening the products page from the home page");
        click(products);
    }

    public String loggedInUserText() {
        logger.debug("Reading the logged-in customer indicator");
        return text(loggedInAs);
    }
}
