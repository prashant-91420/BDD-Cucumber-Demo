Feature: SauceDemo login

  Background:
    Given user is on the SauceDemo login page

  Scenario: Login with valid credentials
    When user enters username "standard_user"
    And user enters password "secret_sauce"
    And user clicks on login button
    Then user should navigate to inventory page
    And page title should be "Products"

  Scenario: Login with invalid username
    When user enters username "invalid_user"
    And user enters password "secret_sauce"
    And user clicks on login button
    Then error message should be displayed
    And error message should display "Username and password do not match any user in this service"

  Scenario: Login with invalid password
    When user enters username "standard_user"
    And user enters password "wrong_password"
    And user clicks on login button
    Then error message should be displayed
    And error message should display "Username and password do not match any user in this service"

  Scenario: Login with empty username
    When user enters username ""
    And user enters password "secret_sauce"
    And user clicks on login button
    Then error message should display "Username is required"

  Scenario: Login with empty password
    When user enters username "standard_user"
    And user enters password ""
    And user clicks on login button
    Then error message should display "Password is required"

  Scenario: Login with locked out user
    When user enters username "locked_out_user"
    And user enters password "secret_sauce"
    And user clicks on login button
    Then error message should display "Sorry, this user has been locked out."
