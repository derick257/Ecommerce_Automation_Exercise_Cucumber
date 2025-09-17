Feature: Login functionality Ecommerce Automation Exercise

  Background:
    Given user is on Login Page

  @Login
  Scenario: login with valid credentials
    When user enters email "rahi@gmail.com" and password "rahul@123"
    And user clicks on login button
    Then user should logged in successfully with user name "Rahul"

  @Login
  Scenario Outline: Login with invalid credentials
    When user enters email "<username>" and password "<password>"
    And user clicks on login button
    Then login failed  message should be displayed

    Examples:
      | username    | password   |
      | derick@jkkl | derick@jkj |
      | jai@jkljlj  | sjiojoj    |
      | rahi@jkjk   | ggjhhg     |

