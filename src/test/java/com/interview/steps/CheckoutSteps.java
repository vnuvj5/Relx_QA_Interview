package com.interview.steps;

import com.interview.pages.CheckoutPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CheckoutSteps {
    private static final Logger LOGGER = LoggerFactory.getLogger(CheckoutSteps.class);

    private CheckoutPage checkoutPage;

    @Then("the delivery address should be displayed")
    public void addressDisplayed() {
        LOGGER.info("Verifying that the delivery address is displayed");
        checkoutPage = new CheckoutPage();
        assertTrue(checkoutPage.addressIsDisplayed());
        LOGGER.info("Delivery address verified successfully");
    }

    @When("the customer places the order using test payment details")
    public void placeOrder() {
        LOGGER.info("Placing the order using configured test payment details");
        if (checkoutPage == null) checkoutPage = new CheckoutPage();
        checkoutPage.placeOrder("RELX interview automation demonstration");
        checkoutPage.enterPaymentAndSubmit("Interview Candidate", "4111111111111111", "123", "12", "2030");
        LOGGER.info("Test payment submitted");
    }

    @Then("the order confirmation should be displayed")
    public void confirmationDisplayed() {
        LOGGER.info("Verifying the order confirmation");
        assertTrue(checkoutPage.orderWasPlaced(), "Order confirmation was not displayed");
        LOGGER.info("Order confirmation verified successfully");
    }
}
