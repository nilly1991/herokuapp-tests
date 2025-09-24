package com.herokuapp.theinternet.loginpagetests;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PositiveLogInTests {

    @Test
    public void logInTest() {
        System.out.println("Starting logIn test");

        // Setup WebDriver
        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();

        try {
            // Open main page
            String url = "https://the-internet.herokuapp.com/";
            driver.get(url);
            System.out.println("Main page is opened.");

            // Click on Form Authentication link
            driver.findElement(By.linkText("Form Authentication")).click();

            // Enter username and password
            driver.findElement(By.id("username")).sendKeys("tomsmith");
            driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Push log in button
            WebElement logInButton = driver.findElement(By.className("radius"));
            wait.until(ExpectedConditions.elementToBeClickable(logInButton));
            logInButton.click();

            // Verifications
            String expectedUrl = "https://the-internet.herokuapp.com/secure";
            assertEquals(expectedUrl, driver.getCurrentUrl(), "URL after login is incorrect");

            // Log out button is visible
            WebElement logOutButton = driver.findElement(By.xpath("//a[@class='button secondary radius']"));
            assertTrue(logOutButton.isDisplayed(), "logOutButton is not visible.");

            // Successful log in message
            String expectedSuccessMessage = "You logged into a secure area!";
            String actualSuccessMessage = driver.findElement(By.id("flash")).getText();
            assertTrue(actualSuccessMessage.contains(expectedSuccessMessage),
                    "actualSuccessMessage does not contain expectedSuccessMessage\nexpectedSuccessMessage: "
                            + expectedSuccessMessage + "\nactualSuccessMessage: " + actualSuccessMessage);

        } finally {
            // Close browser
            driver.quit();
        }
    }
}
