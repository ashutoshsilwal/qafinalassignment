package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

/**
 * Page Object Model for Inventory Page of SauceDemo.
 * Handles product filtering and adding items to cart.
 */
public class InventoryPage {

    // WebDriver instance shared from BaseTest
    // Used for interacting with inventory page elements
    private WebDriver driver;
    // Locator for product filter dropdown
    // Used to sort products (Name, Price, etc.
    private By filterDropdown = By.className("product_sort_container");
    // Locator for "Add to Cart" button of first product (Backpack)
    private By addItem1 = By.id("add-to-cart-sauce-labs-backpack");
    // Locator for "Add to Cart" button of second product (Bike Light)
    private By addItem2 = By.id("add-to-cart-sauce-labs-bike-light");
    // Locator for Cart icon on top-right corner
    // Navigates user to Cart page
    private By cartIcon = By.className("shopping_cart_link");


    // Constructor receives WebDriver from test
     // Maintains same browser session
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }
    // Selects value from filter dropdown
     // Uses Selenium Select class (only for <select> tags)
    public void selectFilter(String value) {
        new Select(driver.findElement(filterDropdown)).selectByValue(value);
    }

    // Clicks Add to Cart for first product
    public void addItem1ToCart() {
        driver.findElement(addItem1).click();
    }
    // Clicks Add to Cart for second product
    public void addItem2ToCart() {
        driver.findElement(addItem2).click();
    }
    // Adds multiple products to cart in one call
    public void addAllItemsToCart() {
        addItem1ToCart();
        addItem2ToCart();
    }
    // Clicks Cart icon
     // Navigates user from Inventory page to Cart page
    public void openCart() {
        driver.findElement(cartIcon).click();
    }
}
