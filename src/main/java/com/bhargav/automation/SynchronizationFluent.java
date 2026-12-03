
package com.bhargav.automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

public class SynchronizationFluent {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open website
        driver.get("https://the-internet.herokuapp.com/login");

        // Create Fluent Wait
        FluentWait<WebDriver> wait =
                new FluentWait<>(driver)

                        // Maximum wait time
                        .withTimeout(Duration.ofSeconds(15))

                        // Check every 500 milliseconds
                        .pollingEvery(Duration.ofMillis(500))

                        // Ignore exception
                        .ignoring(NoSuchElementException.class);

        // Wait for username field
        WebElement username = wait.until(d -> {

            WebElement element =
                    d.findElement(By.id("username"));

            if (element.isDisplayed()) {
                return element;
            }

            return null;
        });

        username.sendKeys("tomsmith");

        // Wait for password field
        WebElement password = wait.until(d -> {

            WebElement element =
                    d.findElement(By.id("password"));

            if (element.isDisplayed()) {
                return element;
            }

            return null;
        });

        password.sendKeys("SuperSecretPassword!");

        // Wait for login button
        WebElement login = wait.until(d -> {

            WebElement element =
                    d.findElement(By.cssSelector("button[type='submit']"));

            if (element.isDisplayed() && element.isEnabled()) {
                return element;
            }

            return null;
        });

        login.click();

        // Wait for successful login message
        WebElement message = wait.until(d -> {

            WebElement element =
                    d.findElement(By.id("flash"));

            if (element.isDisplayed()
                    && element.getText().contains("You logged into a secure area!")) {
                return element;
            }

            return null;
        });

        System.out.println("Login Result: " + message.getText());

        driver.quit();
    }
}
