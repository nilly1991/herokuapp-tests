package com.herokuapp.theinternet;


import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import org.testng.annotations.AfterMethod;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.TimeoutException;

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

public class ExceptionsTests {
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
	        
	  @Test      
	  public void notVisibleTest() {
		  
	   
	   
	    // open test page
	    driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

	    // click start button
	    WebElement startButton = driver.findElement(By.xpath("//div[@id='start']/button"));
	    startButton.click();

	    // explicit wait for the finish element to be visible
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement finishElement = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
	    );

	    // get the text after it becomes visible
	    String finishText = finishElement.getText();

	    // assert it contains "Hello World!"
	    Assert.assertTrue(finishText.contains("Hello World!"));	 
	    
	    
	  
	  
	        @Test      
	        public void timeoutTest() {
	            driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

	            WebElement startButton = driver.findElement(By.xpath("//div[@id='start']/button"));
	            startButton.click();

	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));

	            try {
	                WebElement finishElement = wait.until(
	                        ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
	                );

	                String finishText = finishElement.getText();
	                Assert.assertTrue(finishText.contains("Hello World!"));

	            } catch (TimeoutException e) {
	                System.out.println("TimeoutException caught: " + exception.getMessage());
	            }
	        }   // ✅ this closes the method

	    }   // ✅ this closes the class


	
}

	