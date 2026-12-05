package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class XPathAndTextConditions {

    public static void main(String[] args) {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open practice website
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");

        // XPath using exact text
        WebElement submitButton = driver.findElement(
                By.xpath("//button[text()='Submit']")
        );
        System.out.println("Submit button: " + submitButton.getText());

        // XPath using contains text
        WebElement textContains = driver.findElement(
                By.xpath("//button[contains(text(),'Submit')]")
        );
        System.out.println("Contains text: " + textContains.isDisplayed());

        // XPath using multiple conditions with AND
        WebElement andCondition = driver.findElement(
                By.xpath("//input[@name='my-text' and @type='text']")
        );
        andCondition.sendKeys("Multiple AND conditions");

        // XPath using multiple conditions with OR
        WebElement orCondition = driver.findElement(
                By.xpath("//input[@type='text' or @name='my-text']")
        );
        System.out.println("OR condition: " + orCondition.isDisplayed());

        // XPath using text and attribute together
        WebElement textAndAttribute = driver.findElement(
                By.xpath("//button[@type='submit' and text()='Submit']")
        );
        System.out.println("Text and attribute: " + textAndAttribute.isDisplayed());

        // XPath using normalize-space()
        WebElement normalizeSpace = driver.findElement(
                By.xpath("//button[normalize-space()='Submit']")
        );
        System.out.println("Normalize space: " + normalizeSpace.isDisplayed());

        // XPath using contains on attribute
        WebElement containsAttribute = driver.findElement(
                By.xpath("//input[contains(@name,'text')]")
        );
        System.out.println("Contains attribute: " + containsAttribute.isDisplayed());

        // XPath using text() and contains
        WebElement textArea = driver.findElement(
                By.xpath("//textarea[@name='my-textarea']")
        );
        textArea.sendKeys("Learning XPath text and conditions");

        // Close browser
        driver.quit();
    }
}