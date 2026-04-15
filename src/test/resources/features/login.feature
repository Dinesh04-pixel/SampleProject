Feature: Login

  Background:
    Given user is on login page

  Scenario: Login using valid login
    When user enters valid credentials
    And user clicks the login button
    And user should see inventory page
    Then user redirect to login page

  Scenario Outline: Unsuccessful Login with invalid credentials
    When I entered invalid "<username>" and "<password>"
    And user clicks the login button
    Then I see the error message indicating "<error_message>"

    Examples:
      | username    | password        | error_message                                                             |
      | invaliduser | invalidpassword | Epic sadface: Username and password do not match any user in this service |
      | user1       | validpassword   | Epic sadface: Username and password do not match any user in this service |
      | invaliduser | password        | Epic sadface: Username and password do not match any user in this service |
