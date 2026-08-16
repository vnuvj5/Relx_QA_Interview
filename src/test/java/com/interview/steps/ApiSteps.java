package com.interview.steps;

import com.interview.context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import static org.hamcrest.Matchers.*;

public class ApiSteps {
    private final TestContext context;
    private Response response;

    public ApiSteps(TestContext context) { this.context = context; }

    @When("the client requests the product catalog")
    public void requestProducts() { response = context.api().products(); }

    @When("the client searches for product {string} through the API")
    public void searchProducts(String term) { response = context.api().searchProduct(term); }

    @Then("the API response should be successful")
    public void successfulResponse() {
        response.then().statusCode(200).body("responseCode", equalTo(200));
    }

    @Then("the response should contain products")
    public void hasProducts() {
        response.then().body("products", is(not(empty())));
    }

    @Then("every returned product should belong to category {string}")
    public void productsMatchCategory(String category) {
        response.then().body("products.category.category", everyItem(equalToIgnoringCase(category)));
    }
}

