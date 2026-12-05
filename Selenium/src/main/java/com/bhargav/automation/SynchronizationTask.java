
package com.bhargav.automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SynchronizationTask {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("user-name")
                )
        );
        username.sendKeys("standard_user");
        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("password")
                )
        );
        password.sendKeys("secret_sauce");
        WebElement login = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("login-button")
                )
        );
        login.click();

        WebElement heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("title")
                )
        );

        System.out.println("Login successful: " + heading.getText());
        System.out.println("Page Title: " + driver.getTitle());

    }
}
