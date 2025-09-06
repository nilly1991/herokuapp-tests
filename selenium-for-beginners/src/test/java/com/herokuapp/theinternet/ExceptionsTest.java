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

public class ExceptionsTest {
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
	  public void disabledElementTest() {
		  
	   
	   
	    // open test page
	    driver.get("https://the-internet.herokuapp.com/dynamic_controls");

	    // click start button
	    WebElement enableButton = driver.findElement(By.xpath("//button[contains(text(),'Enable')]"));
	    WebElement textField = driver.findElement(By.xpath("//form[@id='input-example']//input"));
	    
	    enableButton.click();

	    // explicit wait for the finish element to be visible
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(textField));

	    textField.sendKeys("My name is Nil!");
	    Assert.assertEquals(textField.getAttribute("value"), "My name is Nil!");	 
	    
	  }


	
}

	