package StepDefinitions;

import Utilities.DriverManager;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.*;
import pages.HamburgerMenuPage;

import java.time.Duration;
import java.util.List;
import java.util.Locale;

public class HamburgerMenuSteps {
    private final WebDriver driver = DriverManager.getDriver();
    private final HamburgerMenuPage menu = new HamburgerMenuPage(driver);

    @And("I open the side menu")
    public void iOpenTheSideMenu() {
        menu.openMenu();
        Assertions.assertTrue(menu.isOpen(), "Side menu did not open.");
    }

    @And("I close the side menu")
    public void iCloseTheSideMenu() {
        menu.closeMenu();
        org.junit.jupiter.api.Assertions.assertFalse(menu.isOpen());
    }


    @Then("The side menu options should be")
    public void theSideMenuOptionsShouldBe(DataTable table) {
        List<String> expected = table.asList();
        List<String> actual = menu.getVisibleOptions();
        for (String opt : expected) {
            boolean present = actual.stream()
                    .anyMatch(a -> a.equalsIgnoreCase(opt.trim()));
            Assertions.assertTrue(present, "Missing option in side menu: " + opt);
        }
    }

    @When("I select {string} from the side menu")
    public void iSelectFromTheSideMenu(String option) {
        menu.clickOption(option);
    }

    @And("I reset app state from the side menu")
    public void iResetAppStateFromTheSideMenu() {
        menu.resetAppState();
    }

    @Then("I should be on the login page")
    public void iShouldBeOnLoginPage() {
        Assertions.assertTrue(driver.findElement(By.id("login-button")).isDisplayed(),
                "Login button not visible");
        Assertions.assertTrue(driver.findElement(By.id("user-name")).isDisplayed(),
                "Username field not visible");
    }
}
