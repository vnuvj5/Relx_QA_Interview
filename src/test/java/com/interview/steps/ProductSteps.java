package com.interview.steps;

import com.interview.context.TestContext;
import com.interview.pages.CartPage;
import com.interview.pages.HomePage;
import com.interview.pages.ProductsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductSteps {
    private static final Logger LOGGER = LoggerFactory.getLogger(ProductSteps.class);

    private final TestContext context;
    private ProductsPage productsPage;
    private CartPage cartPage;

    public ProductSteps(TestContext context) { this.context = context; }

    @When("the customer searches for {string}")
    public void search(String product) {
        LOGGER.info("Searching for product '{}'", product);
        context.selectedProduct(product);
        new HomePage().goToProducts();
        productsPage = new ProductsPage();
        productsPage.searchFor(product);
        assertTrue(productsPage.searchResultsAreVisible());
        LOGGER.info("Search results displayed for product '{}'", product);
    }

    @When("adds the product to the cart")
    public void addToCart() {
        LOGGER.info("Adding the selected product to the cart");
        productsPage.addProductToCart(context.selectedProduct());
        productsPage.continueShopping();
        LOGGER.info("Selected product added to the cart");
    }

    @Then("the cart should contain the product priced {string}")
    public void verifyCart(String expectedPrice) {
        LOGGER.info("Verifying the selected product and expected price in the cart");
        cartPage = new CartPage();
        cartPage.open();
        assertTrue(cartPage.containsProduct(context.selectedProduct()));
        assertEquals(expectedPrice, cartPage.priceFor(context.selectedProduct()));
        LOGGER.info("Cart product and price verified successfully");
    }

    @When("the customer proceeds to checkout")
    public void proceedToCheckout() {
        LOGGER.info("Proceeding to checkout");
        if (cartPage == null) {
            cartPage = new CartPage();
            cartPage.open();
        }
        cartPage.proceedToCheckout();
        LOGGER.info("Checkout page requested");
    }
}

