package com.interview.api;

import com.interview.config.ConfigManager;
import com.interview.model.TestUser;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AutomationExerciseApiClient {
    public AutomationExerciseApiClient() {
        RestAssured.baseURI = ConfigManager.get("api.base.url");
    }

    public Response products() {
        return given().log().ifValidationFails().when().get("/productsList");
    }

    public Response searchProduct(String term) {
        return given().contentType("application/x-www-form-urlencoded")
                .formParam("search_product", term)
                .when().post("/searchProduct");
    }

    public Response createAccount(TestUser user) {
        return given().contentType("application/x-www-form-urlencoded")
                .formParams(
                        "name", user.name(), "email", user.email(), "password", user.password(),
                        "title", "Mr", "birth_date", "10", "birth_month", "5", "birth_year", "1990",
                        "firstname", "Interview", "lastname", "Candidate", "company", "RELX Demo",
                        "address1", "100 Test Automation Way", "address2", "Suite 200",
                        "country", "United States", "zipcode", "30005", "state", "Georgia",
                        "city", "Alpharetta", "mobile_number", "5551234567")
                .when().post("/createAccount");
    }

    public Response verifyLogin(String email, String password) {
        return given().contentType("application/x-www-form-urlencoded")
                .formParams("email", email, "password", password)
                .when().post("/verifyLogin");
    }

    public Response deleteAccount(TestUser user) {
        return given().contentType("application/x-www-form-urlencoded")
                .formParams("email", user.email(), "password", user.password())
                .when().delete("/deleteAccount");
    }
}

