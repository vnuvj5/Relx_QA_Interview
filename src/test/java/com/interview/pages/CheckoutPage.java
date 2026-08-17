package com.interview.pages;

import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {
    private final By addressHeader = By.xpath("//h2[normalize-space()='Address Details']");
    private final By comment = By.name("message");
    private final By placeOrder = By.cssSelector("a[href='/payment']");
    private final By nameOnCard = By.cssSelector("input[data-qa='name-on-card']");
    private final By cardNumber = By.cssSelector("input[data-qa='card-number']");
    private final By cvc = By.cssSelector("input[data-qa='cvc']");
    private final By expiryMonth = By.cssSelector("input[data-qa='expiry-month']");
    private final By expiryYear = By.cssSelector("input[data-qa='expiry-year']");
    private final By payButton = By.cssSelector("button[data-qa='pay-button']");
    private final By orderPlaced = By.cssSelector("h2[data-qa='order-placed']");

    public boolean addressIsDisplayed() {
        logger.debug("Checking whether the checkout address is displayed");
        return displayed(addressHeader);
    }

    public void placeOrder(String note) {
        logger.debug("Adding the order note and opening the payment page");
        type(comment, note);
        click(placeOrder);
    }

    public void enterPaymentAndSubmit(String name, String number, String securityCode,
                                      String month, String year) {
        logger.debug("Entering configured test payment details");
        type(nameOnCard, name);
        type(cardNumber, number);
        type(cvc, securityCode);
        type(expiryMonth, month);
        type(expiryYear, year);
        click(payButton);
        logger.debug("Test payment form submitted");
    }

    public boolean orderWasPlaced() {
        logger.debug("Checking whether the order confirmation is displayed");
        return displayed(orderPlaced);
    }
}
