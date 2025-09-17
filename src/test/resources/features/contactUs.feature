Feature: Contact us functionality with Data table

  @ContactUs
  Scenario:
    Given user in on Contact Us page
    When user enters form details
      | Name    | Joy                     |
      | Email   | joy@gmail.com           |
      | Subject | cucumber                |
      | Message | Hey, how are you doing! |
    And user clicks on submit button
    Then success message should be displayed


