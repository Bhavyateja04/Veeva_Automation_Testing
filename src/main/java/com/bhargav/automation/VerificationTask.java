package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerificationTask {
    public static void main(String[] args){
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        System.out.println("Username is displayed. "+ driver.findElement(By.id("user-name")).isDisplayed());
        System.out.println("Password is displayed. "+ driver.findElement(By.id("password")).isDisplayed());
        System.out.println("Username field place holder"+driver.findElement(By.id("user-name")).getAttribute("placeholder"));
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        System.out.println("Product title: "+ driver.findElement(By.className("inventory_item_name")).getText());
        System.out.println("Page Title: "+ driver.getTitle());
        driver.close();

    }
}
