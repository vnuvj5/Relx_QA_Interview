package com.interview.steps;

import com.interview.context.TestContext;
import com.interview.model.TestUser;
import com.interview.pages.HomePage;
import com.interview.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CommonSteps {
    private final TestContext context;
    private HomePage homePage;
    private LoginPage loginPage;

    public CommonSteps(TestContext context) { this.context = context; }

    @Given("a unique customer account exists")
    public void createCustomer() {
        TestUser user = TestUser.unique();
        var response = context.api().createAccount(user);
        assertTrue(response.statusCode() == 200,
                () -> "Account API HTTP status: " + response.statusCode());
        assertTrue(response.asString().contains("201"),
                () -> "Account was not created: " + response.asString());
        context.user(user);
        context.accountCreated(true);
    }

    @Given("the customer opens the application")
    public void openApplication() {
        homePage = new HomePage();
        homePage.open();
        assertTrue(homePage.isLoaded(), "Home page did not load");
    }

    @When("the customer logs in with valid credentials")
    public void login() {
        homePage.goToLogin();
        loginPage = new LoginPage();
        loginPage.login(context.user().email(), context.user().password());
    }

    @Then("the customer should be logged in")
    public void verifyLogin() {
        assertTrue(new HomePage().loggedInUserText().contains(context.user().name()));
    }
}

