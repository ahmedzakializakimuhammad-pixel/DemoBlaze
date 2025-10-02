@Regression
Feature: Validate Cart Contents
  Scenario: Ensure that both products are in the cart with accurate details
    Given User logs in with valid data and selects two products to add to cart
    When user Click on the Cart button in the Header
    And Verify that both products are displayed in the cart title and price
    Then Verify Both products are visible in the cart, with their respective titles and prices

    Given Validate that the total amount is displayed correctly for both products in the cart
