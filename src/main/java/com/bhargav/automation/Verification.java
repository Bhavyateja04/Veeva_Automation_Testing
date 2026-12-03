
package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verification {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        // Username verification
        WebElement username = driver.findElement(By.id("user-name"));

        System.out.println("Username displayed: " + username.isDisplayed());
        System.out.println("Username enabled: " + username.isEnabled());
        System.out.println("Username placeholder: " +
                username.getAttribute("placeholder"));

        // Password verification
        WebElement password = driver.findElement(By.id("password"));

        System.out.println("Password displayed: " + password.isDisplayed());
        System.out.println("Password enabled: " + password.isEnabled());

        // Login button verification
        WebElement login = driver.findElement(By.id("login-button"));

        System.out.println("Login displayed: " + login.isDisplayed());
        System.out.println("Login enabled: " + login.isEnabled());

        // Enter credentials
        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");

        login.click();

        // Validate successful login
        WebElement heading = driver.findElement(By.className("title"));

        System.out.println("Page heading: " + heading.getText());
        System.out.println("Page title: " + driver.getTitle());

        driver.quit();
    }
}
