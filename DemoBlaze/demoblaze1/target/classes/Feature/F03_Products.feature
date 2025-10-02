#@Regression
Feature: Verify that Two Products Are Purchased Successfully
  Scenario: Verify that the user can  Add Products to Cart
    Given user log in with valid data
    When Click on Laptops under categories on the homepage
    And Choose Product One
    And Click on the Add to Cart button
    Then the user is add product successfully

    Given Click on home page
    When Click on Laptops under categories on the homepage 2
    And Choose Product Two
    And Click on the Add to Cart button 2
    Then the user is add product successfully 2