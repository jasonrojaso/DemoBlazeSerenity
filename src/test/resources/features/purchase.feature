#Author: fabianrojaso@live.com

Feature: E2E purchase

  Scenario: User completes a successful purchase
    Given Fabian navigates to the store
    When he adds products to the cart
    And he performs the checkout
    Then he should see a successful purchase message