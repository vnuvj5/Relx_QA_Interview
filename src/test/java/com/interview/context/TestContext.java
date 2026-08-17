package com.interview.context;

import com.interview.api.AutomationExerciseApiClient;
import com.interview.model.TestUser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestContext {
    private static final Logger LOGGER = LoggerFactory.getLogger(TestContext.class);

    private TestUser user;
    private String selectedProduct;
    private boolean accountCreated;
    private final AutomationExerciseApiClient apiClient = new AutomationExerciseApiClient();

    public TestUser user() { return user; }
    public void user(TestUser user) {
        this.user = user;
        LOGGER.debug("Scenario customer stored in the test context");
    }
    public String selectedProduct() { return selectedProduct; }
    public void selectedProduct(String product) {
        this.selectedProduct = product;
        LOGGER.debug("Selected product stored in the test context");
    }
    public boolean accountCreated() { return accountCreated; }
    public void accountCreated(boolean value) {
        this.accountCreated = value;
        LOGGER.debug("Scenario account-created state changed to {}", value);
    }
    public AutomationExerciseApiClient api() { return apiClient; }
}
