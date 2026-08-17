package com.interview.steps;

import com.interview.context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.hamcrest.Matchers.*;

public class ApiSteps {
    private static final Logger LOGGER = LoggerFactory.getLogger(ApiSteps.class);

    private final TestContext context;
    private Response response;

    public ApiSteps(TestContext context) { this.context = context; }

    @When("the client requests the product catalog")
    public void requestProducts() {
        LOGGER.info("Requesting the product catalog through the API");
        response = context.api().products();
        LOGGER.info("Product catalog request returned HTTP status {}", response.statusCode());
    }

    @When("the client searches for product {string} through the API")
    public void searchProducts(String term) {
        LOGGER.info("Searching for product '{}' through the API", term);
        response = context.api().searchProduct(term);
        LOGGER.info("Product search request returned HTTP status {}", response.statusCode());
    }

    @Then("the API response should be successful")
    public void successfulResponse() {
        LOGGER.info("Verifying that the API response is successful");
        response.then().statusCode(200).body("responseCode", equalTo(200));
        LOGGER.info("API response status and response code verified");
    }

    @Then("the response should contain products")
    public void hasProducts() {
        LOGGER.info("Verifying that the response contains products");
        response.then().body("products", is(not(empty())));
        LOGGER.info("Product collection is not empty");
    }

    @Then("every returned product should belong to category {string}")
    public void productsMatchCategory(String category) {
        LOGGER.info("Verifying that every returned product belongs to category '{}'", category);
        response.then().body("products.category.category", everyItem(equalToIgnoringCase(category)));
        LOGGER.info("Returned product categories verified successfully");
    }
}
