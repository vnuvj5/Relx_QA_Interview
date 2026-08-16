package com.interview.steps;

import com.interview.pages.CheckoutPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CheckoutSteps {
    private CheckoutPage checkoutPage;

    @Then("the delivery address should be displayed")
    public void addressDisplayed() {
        checkoutPage = new CheckoutPage();
        assertTrue(checkoutPage.addressIsDisplayed());
    }

    @When("the customer places the order using test payment details")
    public void placeOrder() {
        if (checkoutPage == null) checkoutPage = new CheckoutPage();
        checkoutPage.placeOrder("RELX interview automation demonstration");
        checkoutPage.enterPaymentAndSubmit("Interview Candidate", "4111111111111111", "123", "12", "2030");
    }

    @Then("the order confirmation should be displayed")
    public void confirmationDisplayed() {
        assertTrue(checkoutPage.orderWasPlaced(), "Order confirmation was not displayed");
    }
}

