@Regression
Feature: Sign up with an existing username
  Scenario: Try signing up with an existing username
    Given user click on signup icon Negative
    When user enter an existing username and a password
    And user click the Sign Up button
    Then user should see an alert message saying This user already exist