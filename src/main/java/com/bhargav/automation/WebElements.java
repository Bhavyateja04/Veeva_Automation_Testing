package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class WebElements {

    public static void main(String[] args) {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open practice website
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");

        // Identify element using Name
        WebElement textBox = driver.findElement(By.name("my-text"));
        textBox.sendKeys("Selenium Automation");

        // Identify element using ID
        WebElement password = driver.findElement(By.id("my-password"));
        password.sendKeys("Test123");

        // Identify element using Tag Name
        WebElement textArea = driver.findElement(By.tagName("textarea"));
        textArea.sendKeys("Learning Selenium Web Elements");

        // Identify element using CSS Selector
        WebElement submitButton = driver.findElement(By.cssSelector("button"));
        System.out.println("Button Text: " + submitButton.getText());

        // Identify element using Class Name
        WebElement form = driver.findElement(By.className("container"));
        System.out.println("Form is displayed: " + form.isDisplayed());

        // Identify element using Link Text
        driver.findElement(By.linkText("Return to index")).click();

        // Print page title
        System.out.println("Page Title: " + driver.getTitle());

        // Close browser
        driver.quit();
    }
}