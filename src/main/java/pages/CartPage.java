package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object Model for Cart Page of SauceDemo.
 * Handles checkout navigation.
 */
public class CartPage {

    // WebDriver instance shared from test class
    // Used to interact with Cart page elements
    private WebDriver driver;

    // Locator for Checkout button on Cart page
    // ID locator is preferred because it is fast and stab
    private By checkoutButton = By.id("checkout");

    // Constructor
    // Receives WebDriver from test class
    // Maintains same browser session across pages
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCheckout() {
        // Clicks on Checkout button
       // Navigates user from Cart page to Checkout Information page
        driver.findElement(checkoutButton).click();
    }
}
