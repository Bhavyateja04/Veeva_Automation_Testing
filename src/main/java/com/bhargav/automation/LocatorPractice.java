package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.List;

public class LocatorPractice {

    public static void main(String[] args) {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open practice website
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");

        // ================= CSS SELECTORS =================

        // CSS using ID
        WebElement idLocator = driver.findElement(By.cssSelector("#my-text"));
        idLocator.sendKeys("CSS ID Locator");

        // CSS using Class
        WebElement classLocator = driver.findElement(By.cssSelector(".btn"));
        System.out.println("Class locator: " + classLocator.isDisplayed());

        // CSS using Attribute
        WebElement attributeLocator = driver.findElement(
                By.cssSelector("[name='my-password']")
        );
        attributeLocator.sendKeys("Test123");

        // CSS using Tag and Attribute
        WebElement tagAttribute = driver.findElement(
                By.cssSelector("textarea[name='my-textarea']")
        );
        tagAttribute.sendKeys("CSS Tag and Attribute");

        // CSS using Starts With
        WebElement startsWith = driver.findElement(
                By.cssSelector("[name^='my-']")
        );
        System.out.println("Starts with: " + startsWith.isDisplayed());

        // CSS using Contains
        WebElement contains = driver.findElement(
                By.cssSelector("[name*='text']")
        );
        System.out.println("Contains: " + contains.isDisplayed());

        // CSS using Ends With
        WebElement endsWith = driver.findElement(
                By.cssSelector("[name$='select']")
        );
        System.out.println("Ends with: " + endsWith.isDisplayed());


        // ================= XPATH SELECTORS =================

        // XPath using ID
        WebElement xpathID = driver.findElement(
                By.xpath("//*[@id='my-text']")
        );
        System.out.println("XPath ID: " + xpathID.isDisplayed());

        // XPath using Name
        WebElement xpathName = driver.findElement(
                By.xpath("//input[@name='my-text']")
        );
        System.out.println("XPath Name: " + xpathName.isDisplayed());

        // XPath using Multiple Attributes
        WebElement multipleAttributes = driver.findElement(
                By.xpath("//input[@name='my-text' and @type='text']")
        );
        System.out.println("Multiple attributes: " + multipleAttributes.isDisplayed());

        // XPath using Contains
        WebElement xpathContains = driver.findElement(
                By.xpath("//input[contains(@name,'text')]")
        );
        System.out.println("XPath Contains: " + xpathContains.isDisplayed());

        // XPath using Starts With
        WebElement xpathStartsWith = driver.findElement(
                By.xpath("//input[starts-with(@name,'my-')]")
        );
        System.out.println("XPath Starts With: " + xpathStartsWith.isDisplayed());

        // XPath using Exact Text
        WebElement textLocator = driver.findElement(
                By.xpath("//button[text()='Submit']")
        );
        System.out.println("Button Text: " + textLocator.getText());

        // XPath using Contains Text
        WebElement containsText = driver.findElement(
                By.xpath("//button[contains(text(),'Submit')]")
        );
        System.out.println("Contains text: " + containsText.isDisplayed());

        // XPath using OR condition
        WebElement orCondition = driver.findElement(
                By.xpath("//input[@type='text' or @name='my-text']")
        );
        System.out.println("OR condition: " + orCondition.isDisplayed());

        // XPath using Index
        WebElement indexedElement = driver.findElement(
                By.xpath("(//input)[1]")
        );
        System.out.println("Indexed element: " + indexedElement.isDisplayed());

        // XPath using Last
        WebElement lastElement = driver.findElement(
                By.xpath("(//input)[last()]")
        );
        System.out.println("Last element: " + lastElement.isDisplayed());

        // Find multiple matching elements
        List<WebElement> inputElements = driver.findElements(By.xpath("//input"));

        System.out.println("Total input elements: " + inputElements.size());

        // Close browser
        driver.quit();
    }
}