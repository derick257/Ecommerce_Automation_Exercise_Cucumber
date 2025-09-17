Feature: validate Login functionality with Excel file

  Background:
    Given user is on Login Page for DDT

  @Login
  Scenario Outline: login with data from Excel
    When User entered credentials from "<SteetName>"
    And User click on login Button
    Then User should be navigated to homepage with logged in user

    Examples:
      | SheetName |
      | Sheet1    |

