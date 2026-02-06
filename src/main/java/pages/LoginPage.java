package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    // Locator for Username input field
    private By usernameField = By.id("user-name");

    private By passwordField = By.id("password");
    // Locator for Password input field

    // Locator for Login button
    private By loginButton = By.id("login-button");

    // Locator for login error message
    private By errorMessage = By.cssSelector("[data-test='error']");

    // Constructor of LoginPage
    // Receives WebDriver from test class
    // Assigns it to local driver variable
    // Ensures same browser session is used across test and pag
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Method to enter username
    // Takes username as parameter so test data stays in test class
     // sendKeys() types value into username field
    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    // Method to enter password
    // Keeps login logic reusable and readable
    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }
    // Method to click Login button
// Separates UI action from test logic
    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }
}
