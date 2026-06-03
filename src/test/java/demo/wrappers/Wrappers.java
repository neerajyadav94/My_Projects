package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
   

    public static boolean click(WebElement elementToClick, WebDriver driver) throws InterruptedException {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.elementToBeClickable(elementToClick));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elementToClick);
            Thread.sleep(2000);
            try {
                elementToClick.clear();
                elementToClick.click();
            } catch (Exception e) {
                // fallback
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", elementToClick);
            }
            return true;
        } catch (Exception e) {
            System.out.println("Click failed: " + e.getMessage());
            return false;
        }
    }


    public static boolean sendKeys(WebDriver driver, WebElement inputBox, String keysToSend) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(inputBox));

            inputBox.sendKeys(keysToSend);
            System.out.println("Typed: " + keysToSend);
            return true;
        } catch (Exception e) {
            System.out.println("SendKeys failed: " + e.getMessage());
            return false;
        }
    }

}
