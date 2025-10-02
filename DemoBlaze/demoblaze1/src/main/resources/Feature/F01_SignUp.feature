@Regression
Feature: User Can Sign Up To The System
  Scenario: Verify that User Can Sign Up Successfully
    Given user click on signup icon
    When fill in the username and password in the signup form
    And click on the signup button
    Then the user is signup successfully