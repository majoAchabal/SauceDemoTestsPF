package StepDefinitions;

import Utilities.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import pages.CartPage;

public class CartSteps {
    private final WebDriver driver = DriverManager.getDriver();
    private final CartPage cart = new CartPage(driver);

    @And("I ensure the cart is empty")
    public void iEnsureTheCartIsEmpty() {
        cart.waitForCart();
        Assertions.assertTrue(cart.isEmpty());
    }

    @And("I ensure the cart is not empty")
    public void iEnsureTheCartIsNotEmpty() {
        cart.waitForCart();
        Assertions.assertFalse(cart.isEmpty());
    }

    @When("I click on the checkout button")
    public void iClickOnTheCheckoutButton() {
        cart.clickOnCheckoutButton();
    }

    @Then("I should remain on the cart page")
    public void iShouldRemainOnTheCartPage() {
        Assertions.assertTrue(cart.isAtCartPage());
    }

    @Then("The cart should be empty")
    public void theCartShouldBeEmpty() {
        cart.waitForCart();
        Assertions.assertTrue(cart.isEmpty());
    }

    @Then("The cart badge should not be visible")
    public void theCartBadgeShouldNotBeVisible() {
        Assertions.assertFalse(cart.isBadgeVisible());
    }
}
