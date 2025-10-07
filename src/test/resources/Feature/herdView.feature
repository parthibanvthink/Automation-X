Feature: Herdex Test Automation for both smoke and regression testing flow.

  @Smoke @Regression
  Scenario: Verify login screen is displayed
    Given the app is launched
    Then the login screen should be visible

  @Regression
  Scenario: Attempt login with invalid credentials
    When I enter invalid login credentials and verify the error message

  @Smoke @Regression
  Scenario: Login with valid credentials
    When I enter valid login credentials and verify ticket list page

  @Smoke @Regression
  Scenario: Verify dashboard page redirection
    When I verify user is redirected to the ticket list page

  @Smoke @Regression
  Scenario: Verify dashboard menu view
    When I check dashboard menu icon and verify menu view
