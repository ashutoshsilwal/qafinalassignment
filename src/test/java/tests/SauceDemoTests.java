
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;


public class SauceDemoTests extends BaseTest {

    @Test(priority = 1)
    public void loginWithInvalidUser() {
        // Create LoginPage object using driver
        LoginPage login = new LoginPage(driver);
        // Enter locked_out username
        login.enterUsername("locked_out_user");
        // Enter valid password
        login.enterPassword("secret_sauce");
        // Click Login button
        login.clickLogin();
// Verify error message contains "locked out"
        Assert.assertTrue(login.getErrorMessage().contains("locked out"),
                "Locked user error message not displayed");
    }

    @Test(priority = 2)
    public void loginWithValidUser() {
        // Create LoginPage object
        LoginPage login = new LoginPage(driver);
        // Enter valid username
        login.enterUsername("standard_user");
        // Enter password
        login.enterPassword("secret_sauce");
        // Click Login
        login.clickLogin();
        // Verify user is redirected to inventory page
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
                "User not redirected to inventory page after login");
    }

    @Test(priority = 3)
    public void filterProducts() {
        LoginPage login = new LoginPage(driver);
        // Login steps
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();
        // Create InventoryPage object
        InventoryPage inventory = new InventoryPage(driver);
        // Apply Z to A filter
        inventory.selectFilter("za");
        // Apply Low to High price filter
        inventory.selectFilter("lohi");
        // Verify inventory page is still displayed
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
                "Inventory page not displayed after filtering");
    }

    @Test(priority = 4)
    public void addItemsToCart() {

        LoginPage login = new LoginPage(driver);
        // Login steps
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();
        // Inventory actions

        InventoryPage inventory = new InventoryPage(driver);
        // Add first product to cart
        inventory.addItem1ToCart();
        // Add second product to cart
        inventory.addItem2ToCart();
        // Open cart page
        inventory.openCart();

        Assert.assertTrue(driver.getCurrentUrl().contains("cart"),
                "Cart page not displayed after adding items");
    }

    @Test(priority = 5)
    public void performCheckout() {

        LoginPage login = new LoginPage(driver);
        // Verify cart page is opened

        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();
// Add items to cart
        InventoryPage inventory = new InventoryPage(driver);
        inventory.addItem1ToCart();
        inventory.addItem2ToCart();
        inventory.openCart();
// Cart page actions
        CartPage cart = new CartPage(driver);
        cart.clickCheckout();
        // Checkout page actions

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.enterFirstName("Ashutosh");
        checkout.enterLastName("Silwal");
        checkout.enterPostalCode("1235");
        checkout.clickContinue();
        checkout.clickFinish();
// Verify order confirmation message
        Assert.assertEquals(checkout.getConfirmationMessage(),
                "Thank you for your order!",
                "Order confirmation message mismatch");
    }
}