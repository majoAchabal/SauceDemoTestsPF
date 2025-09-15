package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {
    WebDriver driver;

    @FindBy(css = ".title")
    WebElement title;


    @FindBy(css = "#checkout, [data-test='checkout'], button[name='checkout']")
    WebElement checkoutButton;

    public CartPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    public boolean isAtCartPage() {
        try {
            return driver.getCurrentUrl().contains("cart")
                    && title.isDisplayed()
                    && "Your Cart".equalsIgnoreCase(title.getText());
        } catch (Exception e) {
            return false;
        }
    }
    public void waitForCart() {
        new WebDriverWait(driver, java.time.Duration.ofSeconds(8))
                .until(ExpectedConditions.urlContains("cart"));
        new WebDriverWait(driver, java.time.Duration.ofSeconds(8))
                .until(ExpectedConditions.textToBePresentInElement(title, "Your Cart"));
    }


    public boolean isBadgeVisible() {
        return !driver.findElements(By.cssSelector(".shopping_cart_badge")).isEmpty();
    }


    public boolean isEmpty() {
        return driver.findElements(By.cssSelector(".cart_item")).isEmpty();
    }

    public void clickOnCheckoutButton(){
        checkoutButton.click();
    }
}
