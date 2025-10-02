@Regression
Feature: Verify that Two Products Are Purchased Successfully
  Scenario: Verify that the user can Add same product twice to cart
    Given user log in with valid data 1
    When Click on Laptops under categories on the homepage 1
    And add a product to the cart
    And user add the same product again
    Then The cart should show updated quantity or price correctly