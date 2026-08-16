@api @regression
Feature: Product catalog API
  The product API must provide usable catalog and search results.

  Scenario: Retrieve the product catalog
    When the client requests the product catalog
    Then the API response should be successful
    And the response should contain products

  Scenario: Search for tops
    When the client searches for product "top" through the API
    Then the API response should be successful
    And the response should contain products

