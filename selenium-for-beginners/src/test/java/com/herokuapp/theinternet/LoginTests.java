package com.herokuapp.theinternet;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginTests {
	private WebDriver driver;
	
	
	@Parameters({ "browser" })
	@BeforeMethod(alwaysRun = true)
	private void setUp (String browser) {
		
//		creqte driver
		switch (browser.toLowerCase()) {
        case "chrome":
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            break;
			
        case "firefox":
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
            break;

        default:
            System.out.println("Unknown browser: " + browser + ". Starting Chrome instead.");
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            break;
            
		}
		
		
		
		
//		WebDriverManager.chromedriver().setup();
//		driver = new ChromeDriver();

		// maximize browser window
		driver.manage().window().maximize();
		
//		implicit wait
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		
	}
	
	
	@AfterMethod(alwaysRun = true)
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	
	

	@Test(priority = 1, groups = { "positiveTests", "smokeTests" })
	public void positiveLoginTest() {
		System.out.println("Starting positiveLoginTest");

//		open test page
		String url = "https://the-internet.herokuapp.com/login";
		driver.get(url);
		System.out.println("Page is opened.");

//		enter username
		WebElement username = driver.findElement(By.id("username"));
		username.sendKeys("tomsmith");

//		enter password
		WebElement password = driver.findElement(By.name("password"));
		password.sendKeys("SuperSecretPassword!");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
//		click login button		
		WebElement logInButton = driver.findElement(By.tagName("button"));
		wait.until(ExpectedConditions.elementToBeClickable(logInButton));
		logInButton.click();

//		
//		verifications:

//		new url
		String expectedUrl = "https://the-internet.herokuapp.com/secure";
		String actualUrl = driver.getCurrentUrl();
		Assert.assertEquals(actualUrl, expectedUrl, "Actual page url is not the same as expected");

//			logout button is visible
		WebElement logOutButton = driver.findElement(By.xpath("//a[@class='button secondary radius']"));
		Assert.assertTrue(logOutButton.isDisplayed(), "Log Out Button is not visible");

//			successful login message
		WebElement successMessage = driver.findElement(By.id("flash"));
		String expectedMessage = "You logged into a secure area!";
		String actualMessage = successMessage.getText();
//		Assert.assertEquals(actualMessage, expectedMessage, "Actual message is not the same as expected");
		Assert.assertTrue(actualMessage.contains(expectedMessage),
				"Actual message does not contain expected message.\nActual Message: " + actualMessage
						+ "\nExpected Message:" + expectedMessage);


	}
	
	
	
	@Parameters({ "username", "password", "expectedMessage" })

	@Test(priority = 2, groups = { "negativeTests", "smokeTests" })
	public void negativeLoginTests(String username, String password, String expectedMessage) {
		System.out.println("Starting negativeLoginTests with" + username + "and" + password);

//		open test page
		String url = "https://the-internet.herokuapp.com/login";
		driver.get(url);
		System.out.println("Page is opened.");

//		enter username
		WebElement usernameElement = driver.findElement(By.id("username"));
		usernameElement.sendKeys(username);
  

//		enter password
		WebElement passwordElement = driver.findElement(By.name("password"));
		passwordElement.sendKeys(password);

//		click login button		
		WebElement logInButton = driver.findElement(By.tagName("button"));
		logInButton.click();
		
		//sleep(1500);

//			Invalid login message
		WebElement successMessage = driver.findElement(By.id("flash"));
//		String expectedMessage = "Your username is invalid!";
		String actualMessage = successMessage.getText();
//		Assert.assertEquals(actualMessage, expectedMessage, "Actual message is not the same as expected");
		Assert.assertTrue(actualMessage.contains(expectedMessage),
				"Actual message does not contain expected message.\nActual Message: " + actualMessage
						+ "\nExpected Message:" + expectedMessage);

	}
		
	}
	

	  
	 

