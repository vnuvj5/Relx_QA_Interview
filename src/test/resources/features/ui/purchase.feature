@ui @smoke @demo
Feature: Customer purchase journey
  As an online customer
  I want to find and purchase a product
  So that I can validate the critical e-commerce journey

  Background:
    Given a unique customer account exists
    And the customer opens the application

  Scenario: Registered customer completes checkout
    When the customer logs in with valid credentials
    Then the customer should be logged in
    When the customer searches for "Blue Top"
    And adds the product to the cart
    Then the cart should contain the product priced "Rs. 500"
    When the customer proceeds to checkout
    Then the delivery address should be displayed
    When the customer places the order using test payment details
    Then the order confirmation should be displayed

