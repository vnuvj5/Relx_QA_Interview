@ui @regression
Feature: Customer authentication
  Login failures must give the customer a clear and safe error.

  Scenario Outline: Reject invalid credentials
    Given the login page is open
    When the customer attempts login with email "<email>" and password "<password>"
    Then the login error should be "Your email or password is incorrect!"

    Examples:
      | email                       | password       |
      | unknown.user@example.com    | Incorrect@123  |
      | malformed-email             | Incorrect@123  |

