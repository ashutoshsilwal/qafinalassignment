package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    // WebDriver declared as protected so child test classes can use it

    protected WebDriver driver;

    // This method runs BEFORE every @Test method

    @BeforeMethod
    public void setUp() {
        // Launch Chrome browser
        driver = new ChromeDriver();
        // Maximize the browser window
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // Navigate to SauceDemo application
        driver.get("https://www.saucedemo.com/");
    }

}

