package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class CssSelectors {

    public static void main(String[] args) {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open practice website
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");

        // CSS Selector using ID
        WebElement textBox = driver.findElement(By.cssSelector("#my-text"));
        textBox.sendKeys("CSS Selector Practice");

        // CSS Selector using Attribute
        WebElement password = driver.findElement(By.cssSelector("[name='my-password']"));
        password.sendKeys("Test123");

        // CSS Selector using Tag and Attribute
        WebElement textArea = driver.findElement(By.cssSelector("textarea[name='my-textarea']"));
        textArea.sendKeys("Practicing attribute locators");

        // CSS Selector using Class
        WebElement submitButton = driver.findElement(By.cssSelector(".btn"));
        System.out.println("Button Text: " + submitButton.getText());

        // CSS Selector using Tag and Class
        WebElement button = driver.findElement(By.cssSelector("button.btn"));
        System.out.println("Button is displayed: " + button.isDisplayed());

        // CSS Selector using Attribute value
        WebElement dropdown = driver.findElement(By.cssSelector("select[name='my-select']"));
        System.out.println("Dropdown is displayed: " + dropdown.isDisplayed());

        // CSS Selector using Attribute starts with
        WebElement element = driver.findElement(By.cssSelector("[name^='my-']"));
        System.out.println("Element found: " + element.isDisplayed());

        // CSS Selector using Attribute contains
        WebElement elementContains = driver.findElement(By.cssSelector("[name*='text']"));
        System.out.println("Element found using contains: " + elementContains.isDisplayed());

        // CSS Selector using Attribute ends with
        WebElement elementEnds = driver.findElement(By.cssSelector("[name$='select']"));
        System.out.println("Element found using ends with: " + elementEnds.isDisplayed());

        // Close browser
        driver.quit();
    }
}