package com.interview.steps;

import com.interview.pages.HomePage;
import com.interview.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AuthenticationSteps {
    private LoginPage loginPage;

    @Given("the login page is open")
    public void openLoginPage() {
        HomePage home = new HomePage();
        home.open();
        assertTrue(home.isLoaded());
        home.goToLogin();
        loginPage = new LoginPage();
    }

    @When("the customer attempts login with email {string} and password {string}")
    public void invalidLogin(String email, String password) {
        loginPage.login(email, password);
    }

    @Then("the login error should be {string}")
    public void verifyError(String expected) {
        assertEquals(expected, loginPage.errorMessage());
    }
}

