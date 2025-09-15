package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;



import java.util.List;

public class HomePage {
    WebDriver driver;

    @FindBy(className = "app_logo")
    WebElement sauceDemoTitle;

    @FindBy(className = "inventory_item_name")
    List<WebElement> productNames;

    @FindBy(className = "shopping_cart_link")
    WebElement cartIcon;

    @FindBy(css = ".product_sort_container, [data-test='product_sort_container'], [data-test='product-sort-container']")
    WebElement sortDropdown;

    @FindBy(css = ".title")
    WebElement productsTitle;

    public HomePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean sauceDemoTitleIsDisplayed() {
        if(sauceDemoTitle.isDisplayed()){
            return true;
        }
        return false;
    }

    public boolean productIsDisplayed(String expectedProductName){
        String actualProductName = "";
        for (WebElement element: productNames){
            actualProductName = element.getText();
            if(actualProductName.equalsIgnoreCase(expectedProductName)){
                return true;
            }
        }
        return false;
    }

    // dentro de HomePage.java
    public void openProductDetails(String productName){
        for (WebElement el : productNames) {
            if (el.getText().equalsIgnoreCase(productName)) {
                el.click();
                return;
            }
        }
        throw new org.openqa.selenium.NoSuchElementException("Product not found: " + productName);
    }


    public void addProductToCart(String productName){
        //add-to-cart-Sauce-Labs-Backpack
        // add-to-cart-sauce-labs-backpack
        String productId = "add-to-cart-"+productName.replace(" ", "-").toLowerCase();
        WebElement addToCartButton = driver.findElement(By.id(productId));
        addToCartButton.click();
    }

    public void clickOnCartIcon(){
        cartIcon.click();
    }

    public void selectSortByValue(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(sortDropdown));
        wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));

        new Select(sortDropdown).selectByValue(value);

        // espera a que la opción quede realmente seleccionada
        wait.until(d -> value.equals(new Select(sortDropdown)
                .getFirstSelectedOption().getAttribute("value")));
    }

    public boolean waitFirstProductIs(String expected) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(d -> {
            java.util.List<WebElement> items = d.findElements(By.className("inventory_item_name"));
            return !items.isEmpty() && expected.equals(items.get(0).getText());
        });
    }

    public String getFirstProductName() {
        List<WebElement> items = driver.findElements(By.className("inventory_item_name"));
        return items.isEmpty() ? "" : items.get(0).getText();
    }





}
