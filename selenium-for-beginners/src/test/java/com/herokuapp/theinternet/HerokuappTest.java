package com.herokuapp.theinternet;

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

public class HerokuappTest {
	private WebDriver driver;
	
    // Page Objects
	class dropdownTest {
        private WebDriver driver;
        private By dropdown = (By.id("dropdown");
        private By dropdown2 = (By.xpath("//*[@id='dropdown']/option[2]");
 
        public dropdownTest(WebDriver driver) {
            this.driver = driver;
        }
        
        public void open() {
            driver.get("https://the-internet.herokuapp.com/dropdown");
        }
		
        public void selectOption1() {
            driver.findElement(dropdown).click();
            driver.findElement(dropdown2).click();
		
		 // click dropdown 1
		WebElement dropdown1 = driver.findElement(By.xpath("//*[@id='dropdown']/option[2]"));
		dropdown1.click();

		
		
	}

	

	@Parameters({ "browser" })
	@BeforeMethod(alwaysRun = true)
	private void setUp(String browser) {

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
	public void dropdownTest() {
		System.out.println("Starting dropdownTest");

//		open test page
		String url = "https://the-internet.herokuapp.com/dropdown";
		driver.get(url);
		System.out.println("Page is opened.");
		
		 // select dropdown 
		WebElement dropdown = driver.findElement(By.id("dropdown"));
		dropdown.click();
		
		 // click dropdown 1
		WebElement dropdown1 = driver.findElement(By.xpath("//*[@id='dropdown']/option[2]"));
		dropdown1.click();

	}
	
	

	@Test
	public void typosTest() {
	    System.out.println("Starting typosTest");

	    // open test page
	    driver.get("https://the-internet.herokuapp.com/typos");

	    // Find the second paragraph (the one with possible typos)
	    WebElement paragraph = driver.findElement(By.xpath("//div[@class='example']/p[2]"));
	    String actualText = paragraph.getText();

	    // Expected versions
	    String expectedCorrect = "Sometimes you'll see a typo, other times you won't.";
	    String expectedTypo    = "Sometimes you'll see a typo, other times you won,t.";

	    if (actualText.equals(expectedCorrect)) {
	        System.out.println("✅ No typo found.");
	    } else if (actualText.equals(expectedTypo)) {
	        System.out.println("❌ Typo detected!");
	        Assert.fail("Text contains a typo!");
	    } else {
	        Assert.fail("Unexpected text: " + actualText);
	    }
	}
	

	/*
	 * @Test public void positiveForgotPasswordTest() {
	 * driver.get("https://the-internet.herokuapp.com/forgot_password");
	 * 
	 * // Find the email input and button WebElement emailInput =
	 * driver.findElement(By.id("email")); WebElement retrieveButton =
	 * driver.findElement(By.id("form_submit"));
	 * 
	 * // Enter a valid email and submit String testEmail = "test@example.com";
	 * emailInput.sendKeys(testEmail); retrieveButton.click();
	 * 
	 * // Confirm success message on result page WebElement message =
	 * driver.findElement(By.id("content")); String resultText = message.getText();
	 * 
	 * Assert.assertTrue(resultText.contains("Your e-mail's been sent!"),
	 * "Expected confirmation message not found. Actual:\n" + resultText); }
	 */

	@Test
    public void uploadTest() {
        System.out.println("Starting uploadTest");

        // open test page
        driver.get("https://the-internet.herokuapp.com/upload");

        // choose file by sending absolute path
        String filePath = "/Users/nil/Downloads/Untitled-1.pdf";
        String fileName = filePath.substring(filePath.lastIndexOf("/") + 1);

        WebElement fileInput = driver.findElement(By.id("file-upload"));
        fileInput.sendKeys(filePath);

        // click upload button
        WebElement submit = driver.findElement(By.id("file-submit"));
        submit.click();

        // wait for uploaded-files element to appear
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement uploadedFiles = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("uploaded-files"))
        );

        // assert file uploaded correctly
        Assert.assertEquals(uploadedFiles.getText(), fileName, "File not uploaded correctly!");
    }
	
	
	@Test
    public void downloadTest() {
        System.out.println("Starting downloadTest");

        // open test page
        driver.get("https://the-internet.herokuapp.com/download");

        // download test_file.txt
        WebElement download = driver.findElement(By.xpath("//*[@id='content']/div/a[12]"));
        download.click();

    }
	
	
	@Test
    public void authTest() {
        System.out.println("Starting authTest");


        // Navigate with credentials in the URL
        driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");

        // Verify success message
        WebElement message = driver.findElement(By.cssSelector("div.example p"));
        String actualText = message.getText();

        Assert.assertTrue(actualText.contains("Congratulations!"),
                "Authentication failed! Actual text: " + actualText);

    }

}
