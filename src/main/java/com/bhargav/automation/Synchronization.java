package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Synchronization {
    public static void main(String[] args){
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("After 10 seconds");
        WebElement username=driver.findElement(By.name("user-name"));
        username.sendKeys("standard_user");
        WebElement password=driver.findElement(By.name("password"));
        password.sendKeys("secret_sauce");
        WebElement login=driver.findElement(By.name("login-button"));
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(
                By.name("login-button")
        ));
        login.click();
    }
}
