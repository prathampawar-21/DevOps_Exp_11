package com.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginPageTest {

    // Declare the WebDriver instance
    private WebDriver driver;

    // This method will run BEFORE each test method
    @BeforeMethod
    public void setUp() {
        // WebDriverManager automatically sets up the chromedriver
        WebDriverManager.chromedriver().setup();
        // Initialize the WebDriver to be a Chrome browser
        driver = new ChromeDriver();
    }

    // This is the actual test case
    @Test
    public void testSuccessfulLogin() {
        // 1. Navigate to the login page
        driver.get("https://the-internet.herokuapp.com/login");

        // 2. Find the UI components (username, password, login button)
        WebElement usernameInput = driver.findElement(By.id("username"));
        WebElement passwordInput = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));

        // 3. Interact with the components
        usernameInput.sendKeys("tomsmith");
        passwordInput.sendKeys("SuperSecretPassword!");
        loginButton.click();

        // 4. Verify the result with an assertion
        // After a successful login, a success message is displayed. Let's check for it.
        WebElement successMessage = driver.findElement(By.id("flash"));
        String messageText = successMessage.getText();

        // Assert that the message contains the text "You logged into a secure area!"
        Assert.assertTrue(messageText.contains("You logged into a secure area!"), "Login success message not found!");
        System.out.println("Test Passed: Login was successful and verified.");
    }

    // This method will run AFTER each test method
    @AfterMethod
    public void tearDown() {
        // Close the browser to clean up
        if (driver != null) {
            driver.quit();
        }
    }
}