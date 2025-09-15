Feature: Reset application state clears the cart

  Background: User logged in
    Given I am in sauce demo web page
    When I set the user name text box with "standard_user"
    And I set the password text box with "secret_sauce"
    And I click on the login button

  Scenario: Reset from cart page empties the cart and removes the badge
    And I add the "Sauce Labs Backpack" to the cart
    And I add the "Sauce Labs Bike Light" to the cart
    And I click on the cart icon
    And I ensure the cart is not empty
    And I open the side menu
    And I select "Reset App State" from the side menu
    And I close the side menu
    Then The cart should be empty
    And The cart badge should not be visible


  Scenario: Logout from side menu sends me to login
    And I open the side menu
    When I select "Logout" from the side menu
    Then I should be on the login page
