package com.interview.steps;

import com.interview.context.TestContext;
import com.interview.pages.CartPage;
import com.interview.pages.HomePage;
import com.interview.pages.ProductsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductSteps {
    private final TestContext context;
    private ProductsPage productsPage;
    private CartPage cartPage;

    public ProductSteps(TestContext context) { this.context = context; }

    @When("the customer searches for {string}")
    public void search(String product) {
        context.selectedProduct(product);
        new HomePage().goToProducts();
        productsPage = new ProductsPage();
        productsPage.searchFor(product);
        assertTrue(productsPage.searchResultsAreVisible());
    }

    @When("adds the product to the cart")
    public void addToCart() {
        productsPage.addProductToCart(context.selectedProduct());
        productsPage.continueShopping();
    }

    @Then("the cart should contain the product priced {string}")
    public void verifyCart(String expectedPrice) {
        cartPage = new CartPage();
        cartPage.open();
        assertTrue(cartPage.containsProduct(context.selectedProduct()));
        assertEquals(expectedPrice, cartPage.priceFor(context.selectedProduct()));
    }

    @When("the customer proceeds to checkout")
    public void proceedToCheckout() {
        if (cartPage == null) {
            cartPage = new CartPage();
            cartPage.open();
        }
        cartPage.proceedToCheckout();
    }
}

