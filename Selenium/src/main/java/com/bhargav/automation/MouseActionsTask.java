package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MouseActionsTask {
    public static void main(String[] args){
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        WebElement username=driver.findElement(By.id("user-name"));
        username.sendKeys("standard_user");
        Actions actions=new Actions(driver);
        actions.keyDown(Keys.CONTROL)
                .sendKeys("a")
                .keyUp(Keys.CONTROL)
                .perform();
        WebElement pasword=driver.findElement(By.id("password"));
        pasword.sendKeys("secret_sauce");
        actions.sendKeys(Keys.ENTER)
                .perform();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
      WebElement heading=  wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        System.out.println("Login Successfull "+heading.getText());
        System.out.println("Page Title: "+driver.getTitle());
        driver.quit();
    }
}
