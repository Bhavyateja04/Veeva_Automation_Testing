package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.List;

public class XPathIndexing {

    public static void main(String[] args) {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open practice website
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");

        // Identify all input elements
        List<WebElement> inputElements = driver.findElements(By.xpath("//input"));

        System.out.println("Total input elements: " + inputElements.size());

        // XPath using index - first input
        WebElement firstInput = driver.findElement(By.xpath("(//input)[1]"));
        firstInput.sendKeys("First Input");

        // XPath using index - second input
        WebElement secondInput = driver.findElement(By.xpath("(//input)[2]"));
        secondInput.sendKeys("Second Input");

        // XPath using index - third input
        WebElement thirdInput = driver.findElement(By.xpath("(//input)[3]"));
        System.out.println("Third input displayed: " + thirdInput.isDisplayed());

        // Identify duplicate elements using findElements
        List<WebElement> textInputs = driver.findElements(
                By.xpath("//input[@type='text']")
        );

        System.out.println("Text input elements: " + textInputs.size());

        // Access first matching text input
        WebElement firstTextInput = driver.findElement(
                By.xpath("(//input[@type='text'])[1]")
        );
        System.out.println("First text input: " + firstTextInput.isDisplayed());

        // Access second matching text input
        WebElement secondTextInput = driver.findElement(
                By.xpath("(//input[@type='text'])[2]")
        );
        System.out.println("Second text input: " + secondTextInput.isDisplayed());

        // XPath using index with attribute condition
        WebElement indexedElement = driver.findElement(
                By.xpath("(//input[@name])[2]")
        );
        System.out.println("Indexed element: " + indexedElement.isDisplayed());

        // XPath using last()
        WebElement lastInput = driver.findElement(
                By.xpath("(//input)[last()]")
        );
        System.out.println("Last input displayed: " + lastInput.isDisplayed());

        // XPath using position()
        WebElement positionElement = driver.findElement(
                By.xpath("//input[position()=1]")
        );
        System.out.println("Position element: " + positionElement.isDisplayed());

        // Close browser
        driver.quit();
    }
}