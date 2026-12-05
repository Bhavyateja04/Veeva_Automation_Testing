
package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class CssSelectors {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(1));
        System.out.println("Waiting...");
        WebElement userName =
                driver.findElement(By.cssSelector("#user-name"));

        userName.sendKeys("standard_user");

        WebElement password =
                driver.findElement(By.cssSelector("[name='password']"));

        password.sendKeys("secret_sauce");

        WebElement login =
                driver.findElement(By.cssSelector("#login-button"));

        System.out.println("Username displayed: "
                + userName.isDisplayed());

        System.out.println("Password displayed: "
                + password.isDisplayed());

        System.out.println("Login enabled: "
                + login.isEnabled());

        login.click();

    }
}
