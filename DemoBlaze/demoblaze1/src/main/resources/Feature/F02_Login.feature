@Regression
Feature: Verify that Two Products Are Purchased Successfully
  Scenario: Verify that the user can log in successfully.
    Given user click on log in icon
    When fill in the username and password in the log in form
    And click on the log in button
    Then the user is log in successfully