Feature: Checkout feature

  Background: User should be logged
    Given I am in sauce demo web page
    When I set the user name text box with "standard_user"
    And I set the password text box with "secret_sauce"
    And I click on the login button

@cart
  Scenario: Attempt to checkout with empty cart should not be allowed
    And I click on the cart icon
    And I ensure the cart is empty
    When I click on the checkout button
    Then I should remain on the cart page

  @checkout
  Scenario: Continue without filling checkout info shows required field error
    Given I am in sauce demo web page
    When I set the user name text box with "standard_user"
    And I set the password text box with "secret_sauce"
    And I click on the login button
    And The home page should be displayed
    And I add the "Sauce Labs Backpack" to the cart
    And I click on the cart icon
    And I click on the checkout button
    When I click continue without filling info
    Then I should see the checkout error "Error: First Name is required"



