Feature: Reset from product details

  Background: User logged in
    Given I am in sauce demo web page
    When I set the user name text box with "standard_user"
    And I set the password text box with "secret_sauce"
    And I click on the login button
    And The home page should be displayed

  Scenario: Reset should revert 'Remove' to 'Add to cart' on details page
    And I open details for "Sauce Labs Backpack"
    When I add the product from details
    Then The details button should show "Remove"
    And I reset app state from the side menu
    Then The details button should show "Add to cart"
