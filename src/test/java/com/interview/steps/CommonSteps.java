package com.interview.steps;

import com.interview.context.TestContext;
import com.interview.model.TestUser;
import com.interview.pages.HomePage;
import com.interview.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CommonSteps {
    private static final Logger LOGGER = LoggerFactory.getLogger(CommonSteps.class);

    private final TestContext context;
    private HomePage homePage;
    private LoginPage loginPage;

    public CommonSteps(TestContext context) { this.context = context; }

    @Given("a unique customer account exists")
    public void createCustomer() {
        LOGGER.info("Creating a unique customer account");
        TestUser user = TestUser.unique();
        var response = context.api().createAccount(user);
        LOGGER.info("Account creation returned HTTP status {}", response.statusCode());
        assertTrue(response.statusCode() == 200,
                () -> "Account API HTTP status: " + response.statusCode());
        assertTrue(response.asString().contains("201"),
                () -> "Account was not created: " + response.asString());
        context.user(user);
        context.accountCreated(true);
        LOGGER.info("Unique customer account created successfully");
    }

    @Given("the customer opens the application")
    public void openApplication() {
        LOGGER.info("Opening the application home page");
        homePage = new HomePage();
        homePage.open();
        assertTrue(homePage.isLoaded(), "Home page did not load");
        LOGGER.info("Application home page loaded successfully");
    }

    @When("the customer logs in with valid credentials")
    public void login() {
        LOGGER.info("Logging in with the scenario customer account");
        homePage.goToLogin();
        loginPage = new LoginPage();
        loginPage.login(context.user().email(), context.user().password());
        LOGGER.info("Customer login submitted");
    }

    @Then("the customer should be logged in")
    public void verifyLogin() {
        LOGGER.info("Verifying that the customer is logged in");
        assertTrue(new HomePage().loggedInUserText().contains(context.user().name()));
        LOGGER.info("Customer login verified successfully");
    }
}

