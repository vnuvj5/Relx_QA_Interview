package com.interview.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    private final By loginEmail = By.cssSelector("input[data-qa='login-email']");
    private final By loginPassword = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");
    private final By loginError = By.xpath("//form[@action='/login']/p");

    public void login(String email, String password) {
        logger.debug("Entering customer credentials and submitting the login form");
        type(loginEmail, email);
        type(loginPassword, password);
        click(loginButton);
        logger.debug("Customer login form submitted");
    }

    public String errorMessage() {
        logger.debug("Reading the customer login error message");
        return text(loginError);
    }
}
