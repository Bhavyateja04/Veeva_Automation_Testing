package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class XPathAttributes {

    public static void main(String[] args) {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open practice website
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");

        // XPath using ID attribute
        WebElement idLocator = driver.findElement(By.xpath("//*[@id='my-text']"));
        idLocator.sendKeys("XPath ID Locator");

        // XPath using Name attribute
        WebElement nameLocator = driver.findElement(By.xpath("//*[@name='my-text']"));
        System.out.println("Name locator found: " + nameLocator.isDisplayed());

        // XPath using Type attribute
        WebElement typeLocator = driver.findElement(By.xpath("//input[@type='password']"));
        typeLocator.sendKeys("Test123");

        // XPath using multiple attributes
        WebElement multipleAttributes = driver.findElement(
                By.xpath("//input[@name='my-text' and @type='text']")
        );
        System.out.println("Multiple attributes: " + multipleAttributes.isDisplayed());

        // XPath using Class attribute
        WebElement classLocator = driver.findElement(
                By.xpath("//*[@class='form-control']")
        );
        System.out.println("Class locator found: " + classLocator.isDisplayed());

        // XPath using contains() on attribute
        WebElement containsLocator = driver.findElement(
                By.xpath("//input[contains(@name,'text')]")
        );
        System.out.println("Contains locator found: " + containsLocator.isDisplayed());

        // XPath using starts-with() on attribute
        WebElement startsWithLocator = driver.findElement(
                By.xpath("//input[starts-with(@name,'my-')]")
        );
        System.out.println("Starts-with locator found: " + startsWithLocator.isDisplayed());

        // XPath using tag and attribute
        WebElement tagAttributeLocator = driver.findElement(
                By.xpath("//textarea[@name='my-textarea']")
        );
        tagAttributeLocator.sendKeys("Learning XPath Attribute Locators");

        // Close browser
        driver.quit();
    }
}