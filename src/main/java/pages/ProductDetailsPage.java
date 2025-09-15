package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailsPage {
    WebDriver driver;

    @FindBy(css = ".inventory_details_name")
    WebElement detailsName;

    @FindBy(css = "button.btn_inventory")
    WebElement cartButton;

    public ProductDetailsPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickCartButton() {
        cartButton.click();
    }

    public String getButtonText() {
        try { return cartButton.getText(); } catch (Exception e) { return ""; }
    }

    public boolean isRemoveState() {
        return "Remove".equalsIgnoreCase(getButtonText());
    }

    public boolean isAddState() {
        return "Add to cart".equalsIgnoreCase(getButtonText());
    }
}
