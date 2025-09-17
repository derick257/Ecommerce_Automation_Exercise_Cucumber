Feature: validate search functionality

  Background:
    Given User is on ProductPage

  @Search
  Scenario Outline: Search valid product
    When User enters product name "<ProductName>"  in the search box
    And User clicks on search Button
    Then Related searched products of "<ProductName>" should be displayed

    Examples:
      | ProductName |
      | Jeans       |
      | Top         |
      | Shirt       |



