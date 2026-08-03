Feature: Login

  @smoke
  Scenario: Verify Login
    Given User is on Login Page
    Then username field is displayed
    And password field is displayed
    And keep me logged in checkbox is displayed
    And login logos is displayed
    And login button is displayed

  @smoke @Regression
  Scenario: Validate login page
    Given User is on Login Page
    When Users enters username
    And Users enters password
    And users click on loggin button
    Then dashboard page is displayed