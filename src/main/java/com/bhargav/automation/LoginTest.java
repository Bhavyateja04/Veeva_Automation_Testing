package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://maya.adityauniversity.in/sign-in");
        WebElement username=driver.findElement(By.name("roll_no"));
        username.sendKeys("23P31A1220");
        WebElement password=driver.findElement(By.name("password"));
        password.sendKeys("Bhavya@2005");
        WebElement login = driver.findElement(By.className("form-group"));
        login.click();
        System.out.println("Login button clicked successfully");
    }
}
