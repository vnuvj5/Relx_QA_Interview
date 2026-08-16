package com.interview.context;

import com.interview.api.AutomationExerciseApiClient;
import com.interview.model.TestUser;

public class TestContext {
    private TestUser user;
    private String selectedProduct;
    private boolean accountCreated;
    private final AutomationExerciseApiClient apiClient = new AutomationExerciseApiClient();

    public TestUser user() { return user; }
    public void user(TestUser user) { this.user = user; }
    public String selectedProduct() { return selectedProduct; }
    public void selectedProduct(String product) { this.selectedProduct = product; }
    public boolean accountCreated() { return accountCreated; }
    public void accountCreated(boolean value) { this.accountCreated = value; }
    public AutomationExerciseApiClient api() { return apiClient; }
}

