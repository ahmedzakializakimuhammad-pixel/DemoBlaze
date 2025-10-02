#@Regression
Feature: Purchase Product
  Scenario: Ensure that the user can successfully complete the purchase
    Given User logs in with valid data and selects two products to add to the cart and click on cart
    When The user click on place order
    And User fills in the valid information and clicks on the Purchase button
    Then The User has purchased successfully