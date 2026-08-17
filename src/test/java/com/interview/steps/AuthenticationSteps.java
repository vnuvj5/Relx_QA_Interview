package com.interview.steps;

import com.interview.pages.HomePage;
import com.interview.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AuthenticationSteps {
    private static final Logger LOGGER = LoggerFactory.getLogger(AuthenticationSteps.class);

    private LoginPage loginPage;

    @Given("the login page is open")
    public void openLoginPage() {
        LOGGER.info("Opening the customer login page");
        HomePage home = new HomePage();
        home.open();
        assertTrue(home.isLoaded());
        home.goToLogin();
        loginPage = new LoginPage();
        LOGGER.info("Customer login page opened successfully");
    }

    @When("the customer attempts login with email {string} and password {string}")
    public void invalidLogin(String email, String password) {
        LOGGER.info("Submitting invalid customer credentials");
        loginPage.login(email, password);
        LOGGER.info("Invalid login request submitted");
    }

    @Then("the login error should be {string}")
    public void verifyError(String expected) {
        LOGGER.info("Verifying the customer login error message");
        assertEquals(expected, loginPage.errorMessage());
        LOGGER.info("Customer login error message verified successfully");
    }
}
