package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HamburgerMenuPage {
    private final WebDriver driver;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement burgerButton;

    @FindBy(id = "react-burger-cross-btn")
    private WebElement closeButton;

    @FindBy(css = ".bm-menu-wrap")
    private WebElement menuWrap;

    // opciones del menú
    @FindBy(id = "inventory_sidebar_link")
    private WebElement allItemsLink;

    @FindBy(id = "about_sidebar_link")
    private WebElement aboutLink;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(id = "reset_sidebar_link")
    private WebElement resetLink;

    @FindBy(css = ".bm-overlay")
    private WebElement overlay;


    public HamburgerMenuPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    private void sleep(long ms){ try { Thread.sleep(ms);} catch (InterruptedException ignored) {} }
    private void jsClickById(String id) {
        ((JavascriptExecutor) driver).executeScript("document.getElementById(arguments[0]).click();", id);
    }

    public void openMenu() {
        burgerButton.click();
        sleep(300); // mini espera por la animación del slide
    }

    public boolean isOpen() {
        try {
            if (menuWrap.isDisplayed()) return true;
        } catch (Exception ignored) {}
        // tolerante: si no engancha el wrap, chequea si alguna opción está visible
        try { return resetLink.isDisplayed() || logoutLink.isDisplayed(); }
        catch (Exception e) { return false; }
    }

    public void closeMenu() {
        jsClickById("react-burger-cross-btn");
        for (int i = 0; i < 8 && isOpen(); i++) sleep(125);
    }


    public List<String> getVisibleOptions() {
        List<String> out = new ArrayList<>();
        addIfVisible(out, allItemsLink);
        addIfVisible(out, aboutLink);
        addIfVisible(out, logoutLink);
        addIfVisible(out, resetLink);
        return out;
    }

    private void addIfVisible(List<String> list, WebElement el) {
        try { if (el.isDisplayed()) list.add(el.getText().trim()); } catch (Exception ignored) {}
    }

    public void clickOption(String optionText) {
        String key = optionText.trim().toLowerCase(Locale.ROOT);
        if (!isOpen()) openMenu();
        // 🚀 click directo por ID (evita "element not interactable" mientras anima)
        switch (key) {
            case "all items":       jsClickById("inventory_sidebar_link"); break;
            case "about":           jsClickById("about_sidebar_link");     break;
            case "logout":          jsClickById("logout_sidebar_link");    break;
            case "reset app state": jsClickById("reset_sidebar_link");     break;
            default: throw new IllegalArgumentException("Unsupported menu option: " + optionText);
        }
        sleep(150);
    }

    public void resetAppState() {
        if (!isOpen()) openMenu();
        jsClickById("reset_sidebar_link");
        sleep(150);
    }

}
