Feature: Home page

  Background: User login into Sauce demo
    Given I am in sauce demo web page
    When I set the user name text box with "standard_user"
    And I set the password text box with "secret_sauce"
    And I click on the login button

    @sorting
  Scenario Outline: Sort inventory by "<mode>"
    When The home page should be displayed
    And I sort products by "<value>"
    Then The first product should be "<first>"

      Examples:
        | mode              | value | first                             |
        | A-Z               | az    | Sauce Labs Backpack               |
        | Z-A               | za    | Test.allTheThings() T-Shirt (Red) |
        | Price Low to High | lohi  | Sauce Labs Onesie                 |
        | Price High to Low | hilo  | Sauce Labs Fleece Jacket          |

