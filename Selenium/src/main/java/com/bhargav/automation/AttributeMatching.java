package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AttributeMatching {

    public static void main(String[] args) {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open practice webpage
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");

        // Exact attribute matching
        WebElement exactMatch = driver.findElement(
                By.cssSelector("input[name='my-text']")
        );
        exactMatch.sendKeys("Exact Matching");

        // Attribute starts with
        WebElement startsWith = driver.findElement(
                By.cssSelector("input[name^='my-']")
        );
        System.out.println("Starts with match: " + startsWith.isDisplayed());

        // Attribute ends with
        WebElement endsWith = driver.findElement(
                By.cssSelector("input[name$='text']")
        );
        System.out.println("Ends with match: " + endsWith.isDisplayed());

        // Attribute contains
        WebElement contains = driver.findElement(
                By.cssSelector("input[name*='text']")
        );
        System.out.println("Contains match: " + contains.isDisplayed());

        // Exact value matching
        WebElement exactValue = driver.findElement(
                By.cssSelector("input[type='text']")
        );
        System.out.println("Exact type match: " + exactValue.isDisplayed());

        // Attribute matching with class
        WebElement classMatch = driver.findElement(
                By.cssSelector("button[class='btn btn-outline-primary']")
        );
        System.out.println("Class match: " + classMatch.isDisplayed());

        // Attribute matching using ID
        WebElement idMatch = driver.findElement(
                By.cssSelector("[id='my-text']")
        );
        System.out.println("ID attribute match: " + idMatch.isDisplayed());

        // Attribute matching using multiple attributes
        WebElement multipleAttributes = driver.findElement(
                By.cssSelector("input[name='my-text'][type='text']")
        );
        System.out.println("Multiple attributes match: " + multipleAttributes.isDisplayed());

        // Close browser
        driver.quit();
    }
}