Feature: Registration Functionality

  Background:
    Given User is on Login_SignUp Page

  @Register
  Scenario: Register a new User with existing email
    When User enters name "rahul" and email "rahi@gmail.com"
    And User clicks on SignUp button
    Then Email already exist message should be displayed

  @Register
  Scenario: Register a new user with unregistered email
    When User enters name "prat" and email "pratiek@gmail.com"
    And User clicks on SignUp button
    Then User should navigate to Registration page
    When User fill Registration details

      | Title        | Mr         |
      | Name         | Prateek    |
      | Password     | prat@123   |
      | Day          | 25         |
      | Month        | 9          |
      | Year         | 1999       |
      | Newsletter   | true       |
      | SpecialOffer | false      |
      | FirstName    | Steve      |
      | LastName     | jobs       |
      | Company      | Apple      |
      | Address1     | Capetown   |
      | Address2     | phase 2    |
      | Country      | Canada     |
      | State        | goa        |
      | City         | goa        |
      | Zipcode      | 45678      |
      | Mobile       | 5678965678 |
    And User clicks on Create Account button
    Then User should navigate to account created Page
    And Account Created message should be displayed





