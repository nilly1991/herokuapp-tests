package dev.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.concurrent.TimeUnit;
import org.testng.annotations.AfterMethod;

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
import org.openqa.selenium.support.ui.Select;


public class FormSubmissionTest {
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
	public void formSubmissionTest() {
		System.out.println("Starting formSubmissionTest");

//		open test page
		String url = "https://www.selenium.dev/selenium/web/web-form.html";
		driver.get(url);
		System.out.println("Page is opened.");

//		enter text input
		WebElement textInput = driver.findElement(By.id("my-text-id"));
		textInput.sendKeys("Nil");

//		implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//		enter password
		WebElement password = driver.findElement(By.name("my-password"));
		password.sendKeys("Hello Darkness my Old Friend");
		
//		Dropdown (select)
		WebElement dropdown = driver.findElement(By.xpath("//select[@class='form-select']"));
		// wrap it with Select
		Select select = new Select(dropdown);
		// select by index (e.g., the 2nd option, index starts at 0)
		select.selectByIndex(3);
		
//		Dropdown (datalist)
		WebElement datalist = driver.findElement(By.name("my-datalist"));
		datalist.sendKeys("San Francisco");
	
		
		// Uncheck checkbox
		WebElement uncheckbox = driver.findElement(By.id("my-check-1"));
		uncheckbox.click();
		
		// Check uncheckedbox
		WebElement checkbox = driver.findElement(By.id("my-check-2"));
		checkbox.click();
		
		
		// Uncheck radio
		WebElement uncheckradio = driver.findElement(By.id("my-radio-1"));
		uncheckradio.click();
		
		// Check radio
		WebElement checkradio = driver.findElement(By.id("my-radio-2"));
		checkradio.click();
		
		//color picker?
		
		
		// Date picker
		WebElement date = driver.findElement(By.name("my-date"));
		date.sendKeys("2020-07-15");
		
		/*
		 * // date picker WebElement date = driver.findElement(By.name("my-date"));
		 * date.click();
		 * 
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		 * 
		 * 
		 * WebElement datepicker = wait.until(ExpectedConditions.elementToBeClickable(
		 * By.xpath("//th[@class='datepicker-switch']"))); datepicker.click();
		 * 
		 * WebElement datepicker2 = wait.until(ExpectedConditions.elementToBeClickable(
		 * By.xpath("//th[@class='datepicker-switch']"))); datepicker2.click();
		 * 
		 * WebElement year2020 = wait.until(ExpectedConditions.elementToBeClickable(
		 * By.xpath("//span[@class='year' and text()='2020']"))); year2020.click();
		 */
		
		
		// Slider
		WebElement slider = driver.findElement(By.name("my-range"));
		slider.sendKeys("2");
		
		 // click submit button 
		 WebElement submitButton = driver.findElement(By.xpath("//button[@class='btn btn-outline-primary mt-3']"));
		 submitButton.click();
		  		  
		  
		  

		 
	}
		
	}
	

	  
	 

