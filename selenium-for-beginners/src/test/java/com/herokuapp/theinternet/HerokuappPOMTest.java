package com.herokuapp.theinternet;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class HerokuappPOMTest {
    private WebDriver driver;

    // ---------------------------
    // Page Objects
    // ---------------------------

    class DropdownPage {
        private WebDriver driver;
        private By dropdown = By.id("dropdown");
        private By option1 = By.xpath("//*[@id='dropdown']/option[2]");

        public DropdownPage(WebDriver driver) {
            this.driver = driver;
        }

        public void open() {
            driver.get("https://the-internet.herokuapp.com/dropdown");
        }

        public void selectOption1() {
            driver.findElement(dropdown).click();
            driver.findElement(option1).click();
        }
    }

    class TyposPage {
        private WebDriver driver;
        private By paragraph = By.xpath("//div[@class='example']/p[2]");

        public TyposPage(WebDriver driver) {
            this.driver = driver;
        }

        public void open() {
            driver.get("https://the-internet.herokuapp.com/typos");
        }

        public String getText() {
            return driver.findElement(paragraph).getText();
        }
    }

    class UploadPage {
        private WebDriver driver;
        private By fileInput = By.id("file-upload");
        private By submit = By.id("file-submit");
        private By uploadedFiles = By.id("uploaded-files");

        public UploadPage(WebDriver driver) {
            this.driver = driver;
        }

        public void open() {
            driver.get("https://the-internet.herokuapp.com/upload");
        }

        public void uploadFile(String filePath) {
            driver.findElement(fileInput).sendKeys(filePath);
            driver.findElement(submit).click();
        }

        public String getUploadedFileName() {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(uploadedFiles)).getText();
        }
    }

    class DownloadPage {
        private WebDriver driver;
        private By fileLink = By.xpath("//*[@id='content']/div/a[12]");

        public DownloadPage(WebDriver driver) {
            this.driver = driver;
        }

        public void open() {
            driver.get("https://the-internet.herokuapp.com/download");
        }

        public void downloadFile() {
            driver.findElement(fileLink).click();
        }
    }

    class AuthPage {
        private WebDriver driver;
        private By message = By.cssSelector("div.example p");

        public AuthPage(WebDriver driver) {
            this.driver = driver;
        }

        public void open() {
            driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
        }

        public String getMessage() {
            return driver.findElement(message).getText();
        }
    }

    // ---------------------------
    // Setup & Teardown
    // ---------------------------

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    private void setUp(@Optional("chrome") String browser) {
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
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
        }
        driver.manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // ---------------------------
    // Tests
    // ---------------------------

    @Test
    public void dropdownTest() {
        DropdownPage page = new DropdownPage(driver);
        page.open();
        page.selectOption1();
    }

    @Test
    public void typosTest() {
        TyposPage page = new TyposPage(driver);
        page.open();

        String actualText = page.getText();
        String expectedCorrect = "Sometimes you'll see a typo, other times you won't.";
        String expectedTypo = "Sometimes you'll see a typo, other times you won,t.";

        if (actualText.equals(expectedCorrect)) {
            System.out.println("✅ No typo found.");
        } else if (actualText.equals(expectedTypo)) {
            Assert.fail("❌ Typo detected!");
        } else {
            Assert.fail("Unexpected text: " + actualText);
        }
    }

    @Test
    public void uploadTest() {
        UploadPage page = new UploadPage(driver);
        page.open();

        String filePath = "/Users/nil/Downloads/Untitled-1.pdf";
        String fileName = filePath.substring(filePath.lastIndexOf("/") + 1);

        page.uploadFile(filePath);
        Assert.assertEquals(page.getUploadedFileName(), fileName, "File not uploaded correctly!");
    }

    @Test
    public void downloadTest() {
        DownloadPage page = new DownloadPage(driver);
        page.open();
        page.downloadFile();
    }

    @Test
    public void authTest() {
        AuthPage page = new AuthPage(driver);
        page.open();

        String actualText = page.getMessage();
        Assert.assertTrue(actualText.contains("Congratulations!"),
                "Authentication failed! Actual text: " + actualText);
    }
}
