package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AbsoluteAndRelativeXPath {

    public static void main(String[] args) {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open practice website
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");

        // Absolute XPath
        WebElement absoluteXPath = driver.findElement(
                By.xpath("/html/body/main/div/form/div/div/input[@name='my-text']")
        );
        absoluteXPath.sendKeys("Absolute XPath Practice");

        // Relative XPath using ID
        WebElement relativeXPath = driver.findElement(
                By.xpath("//*[@id='my-text']")
        );
        System.out.println("Relative XPath: " + relativeXPath.isDisplayed());

        // Relative XPath using Name
        WebElement nameLocator = driver.findElement(
                By.xpath("//input[@name='my-text']")
        );
        System.out.println("Name locator: " + nameLocator.isDisplayed());

        // Relative XPath using multiple attributes
        WebElement multipleAttributes = driver.findElement(
                By.xpath("//input[@name='my-text' and @type='text']")
        );
        System.out.println("Multiple attributes: " + multipleAttributes.isDisplayed());

        // Relative XPath using text
        WebElement submitButton = driver.findElement(
                By.xpath("//button[text()='Submit']")
        );
        System.out.println("Submit button: " + submitButton.getText());

        // Relative XPath using contains
        WebElement containsLocator = driver.findElement(
                By.xpath("//input[contains(@name,'text')]")
        );
        System.out.println("Contains locator: " + containsLocator.isDisplayed());

        // Relative XPath using class
        WebElement classLocator = driver.findElement(
                By.xpath("//*[@class='form-control']")
        );
        System.out.println("Class locator: " + classLocator.isDisplayed());

        // Close browser
        driver.quit();
    }
}