package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.SQLOutput;

public class WebElementCommands {
    public static void main(String[] args){
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        WebElement username=driver.findElement(By.name("user-name"));
        username.sendKeys("standard_user");
        WebElement password=driver.findElement(By.name("password"));
        password.sendKeys("secret_sauce");
        WebElement login=driver.findElement(By.name("login-button"));
        System.out.println("Login is Enabled"+login.isEnabled());
        System.out.println("Username is displayed"+username.isDisplayed());
        login.click();
        System.out.println("Login clicked successfully");
        System.out.println("Page Title"+driver.getTitle());
        driver.quit();
    }
}
