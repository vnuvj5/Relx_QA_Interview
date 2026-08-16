package com.interview.model;

public record TestUser(String name, String email, String password) {
    public static TestUser unique() {
        long suffix = System.currentTimeMillis();
        return new TestUser("Interview User", "relx.qa." + suffix + "@example.com", "Interview@123");
    }
}

