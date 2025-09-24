package com.herokuapp.theinternet.loginpagetests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertTrue;


import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public class NegativeLogInTests {

    WebDriver driver;

    @BeforeEach
    void setUp(TestInfo testInfo) {
        // Read browser from test display name
        String browser = testInfo.getDisplayName().contains("firefox") ? "firefox" : "chrome";
        System.out.println("Create driver: " + browser);

        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions options = new FirefoxOptions();
                options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox");
                driver = new FirefoxDriver(options);
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
        }
        driver.manage().window().maximize();
    }

    @ParameterizedTest(name = "{index} => user={0}, pass={1}, expected={2}, browser={3}")
    @CsvSource({
            "incorrectUsername, SuperSecretPassword!, 'Your username is invalid!', chrome",
            "incorrectUsername, SuperSecretPassword!, 'Your username is invalid!', firefox",
            "tomsmith, incorrectPassword, 'Your password is invalid!', chrome",
            "tomsmith, incorrectPassword, 'Your password is invalid!', firefox"
    })
    void negativeTest(String username, String password, String expectedMessage, String browser) {
        System.out.println("Starting negativeTest with browser: " + browser);

        // Navigate
        driver.get("http://the-internet.herokuapp.com/");
        driver.findElement(By.linkText("Form Authentication")).click();

        // Login attempt
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.className("radius")).click();

        // Wait for error message
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        String actualMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash"))).getText();

        // Verify
        assertTrue(actualMessage.contains(expectedMessage),
                () -> "Expected message: " + expectedMessage + " but got: " + actualMessage);
    }

    @AfterEach
    void tearDown() {
        System.out.println("Close driver");
        if (driver != null) {
            driver.quit();
        }
    }
}
