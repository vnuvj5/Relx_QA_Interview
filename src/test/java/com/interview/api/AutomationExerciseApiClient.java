package com.interview.api;

import com.interview.config.ConfigManager;
import com.interview.model.TestUser;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.restassured.RestAssured.given;

public class AutomationExerciseApiClient {
    private static final Logger LOGGER = LoggerFactory.getLogger(AutomationExerciseApiClient.class);

    public AutomationExerciseApiClient() {
        RestAssured.baseURI = ConfigManager.get("api.base.url");
        LOGGER.debug("Automation Exercise API client initialized");
    }

    public Response products() {
        LOGGER.debug("Sending GET request to /productsList");
        Response response = given().log().ifValidationFails().when().get("/productsList");
        LOGGER.debug("GET /productsList returned HTTP status {}", response.statusCode());
        return response;
    }

    public Response searchProduct(String term) {
        LOGGER.debug("Sending product search request");
        Response response = given().contentType("application/x-www-form-urlencoded")
                .formParam("search_product", term)
                .when().post("/searchProduct");
        LOGGER.debug("POST /searchProduct returned HTTP status {}", response.statusCode());
        return response;
    }

    public Response createAccount(TestUser user) {
        LOGGER.debug("Sending customer account creation request");
        Response response = given().contentType("application/x-www-form-urlencoded")
                .formParams(
                        "name", user.name(), "email", user.email(), "password", user.password(),
                        "title", "Mr", "birth_date", "10", "birth_month", "5", "birth_year", "1990",
                        "firstname", "Interview", "lastname", "Candidate", "company", "RELX Demo",
                        "address1", "100 Test Automation Way", "address2", "Suite 200",
                        "country", "United States", "zipcode", "30005", "state", "Georgia",
                        "city", "Alpharetta", "mobile_number", "5551234567")
                .when().post("/createAccount");
        LOGGER.debug("POST /createAccount returned HTTP status {}", response.statusCode());
        return response;
    }

    public Response verifyLogin(String email, String password) {
        LOGGER.debug("Sending login verification request");
        Response response = given().contentType("application/x-www-form-urlencoded")
                .formParams("email", email, "password", password)
                .when().post("/verifyLogin");
        LOGGER.debug("POST /verifyLogin returned HTTP status {}", response.statusCode());
        return response;
    }

    public Response deleteAccount(TestUser user) {
        LOGGER.debug("Sending customer account deletion request");
        Response response = given().contentType("application/x-www-form-urlencoded")
                .formParams("email", user.email(), "password", user.password())
                .when().delete("/deleteAccount");
        LOGGER.debug("DELETE /deleteAccount returned HTTP status {}", response.statusCode());
        return response;
    }
}

