package StepDefinitions;

import Utilities.DriverManager;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.CheckoutInformationPage;

import java.util.List;

public class CheckoutInformationSteps {
    CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(DriverManager.getDriver());

    @When("I click continue without filling info")
    public void iClickContinueWithoutFillingInfo() {
         checkoutInformationPage.clickOnContinueButton();
    }

    @Then("I should see the checkout error {string}")
    public void iShouldSeeTheCheckoutError(String expected) {
        Assertions.assertEquals(expected, checkoutInformationPage.getErrorText(), "Unexpected error text");
    }


}
