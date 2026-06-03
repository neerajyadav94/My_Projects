package demo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.logging.Logger;
import demo.wrappers.Wrappers;



public class TestCases {
    ChromeDriver driver;

    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }


    @Test
    public void testCase01() throws InterruptedException{

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

        long epochTime = System.currentTimeMillis()/1000;
        
        //Enter name
        WebElement nameBox = driver.findElement(By.xpath("//div[contains(@data-params, 'Name')]//input"));
        Wrappers.click(nameBox, driver);
        Wrappers.sendKeys(driver, nameBox, "Crio Learner");

        //Enter reason for practicing automation
        WebElement practiceAutomation = driver.findElement(By.xpath("//div[contains(@data-params, 'practicing')]//textarea"));
        Wrappers.click(nameBox, driver);
        Wrappers.click(practiceAutomation, driver);
        Wrappers.sendKeys(driver, practiceAutomation, "I want to be the best QA Engineer! 1710572021"+epochTime);

        
        //Select experience
        WebElement experience = driver.findElement(By.id("i22"));
        Wrappers.click(experience, driver);
        
        //Select automation tools known
        WebElement javaCheck = driver.findElement(By.id("i34"));
        Wrappers.click(javaCheck, driver);

        WebElement seleniumCheck = driver.findElement(By.id("i37"));
        Wrappers.click(seleniumCheck, driver);

        WebElement testngCheck = driver.findElement(By.id("i43"));
        Wrappers.click(testngCheck, driver);

        //Select dropdown option
        WebElement dropdown = driver.findElement(By.xpath("//div[@role='listbox']/div"));
        Wrappers.click(dropdown, driver);

        WebElement selectOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']//div[@role='option']//span[text()='Mr']")));
        Wrappers.click(selectOption, driver);

        //Add date
        LocalDate date = LocalDate.now().minusDays(7);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        String formattedDate = date.format(formatter);

        WebElement dateinput = driver.findElement(By.xpath("//div/*[@type ='date']"));
        Wrappers.sendKeys(driver, dateinput, formattedDate);


        //Add time
        WebElement timeHrs = driver.findElement(By.xpath("//div[contains(@data-params,'time')]//input[@aria-label='Hour']"));
        Wrappers.click(timeHrs, driver);
        Wrappers.sendKeys(driver, timeHrs, "07");

        WebElement timeMin = driver.findElement(By.xpath("//div[contains(@data-params,'time')]//input[@aria-label='Minute']"));
        Wrappers.click(timeMin, driver);
        Wrappers.sendKeys(driver, timeMin, "30");   
        

        //Click Submit
        WebElement submitButton = driver.findElement(By.xpath("//div//span[text()='Submit']"));
        Wrappers.click(submitButton, driver);

        //Confirm Thanks message
        WebElement thanksMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div/*[contains(text(),'Thanks')]")));
        thanksMessage.getText().contains("Thanks for submitting your response!");   

    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}