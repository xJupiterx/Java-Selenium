package com.jupiter.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import java.time.Duration;

public class basePage {
    private WebDriver driver;

    public void loginPage(WebDriver driver) {
        this.driver = driver;
    }

    
    
    public void clickElement(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
                wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
            } 
        catch (TimeoutException e) {
                System.out.println("Element not clickable within the wait time.");
        }
    }
    public void sendKeys(By locator, String text){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);
            } catch (TimeoutException e) {
                System.out.println("Element not found within the wait time.");
            }
    }
    public String getText(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // make sure 'driver' is available

        try {
            String text = wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
            return text; // return the value if successful
        } catch (TimeoutException e) {
            System.out.println("Element not found within the wait time.");
            return null; // fallback if element not found
        }
    }
}
