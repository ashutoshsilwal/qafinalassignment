package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class CheckoutPage {

    // WebDriver instance received from test class
    // Used to perform actions on checkout page
    private WebDriver driver;

    // Locator for First Name input field
    private By firstNameField = By.id("first-name");
    // Locator for Last Name input field
    private By lastNameField = By.id("last-name");
    // Locator for Postal Code input field
    private By postalCodeField = By.id("postal-code");
    // Locator for Continue button on checkout info page
    private By continueButton = By.id("continue");
    // Locator for Finish button on checkout overview page
    private By finishButton = By.id("finish");
    // Locator for order confirmation message
    // Displayed after successful checkout
    private By confirmationMessage = By.className("complete-header");


    // Constructor receives WebDriver from test
    // Ensures the same browser session is used
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }
    // Enters first name into checkout form
    // Test data is passed from test class
    public void enterFirstName(String firstName) {
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        // Enters last name into checkout form
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        // Enters postal code into checkout form
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }
    // Clicks Continue button
    // Navigates user to checkout overview page

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }
    // Clicks Finish button
    // Completes order and shows confirmation page

    public void clickFinish() {
        driver.findElement(finishButton).click();
    }

    public void completeCheckout(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
        clickContinue();
        clickFinish();
    }
    // Fetches order confirmation text
    // Used in assertion to verify successful checkout

    public String getConfirmationMessage() {
        return driver.findElement(confirmationMessage).getText();
    }
}
