
package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/buttons");

        Actions actions = new Actions(driver);

        // Double click
        WebElement doubleClick =
                driver.findElement(By.id("doubleClickBtn"));

        actions.doubleClick(doubleClick).perform();

        System.out.println(
                driver.findElement(By.id("doubleClickMessage")).getText()
        );

        WebElement rightClick =
                driver.findElement(By.id("rightClickBtn"));

        actions.contextClick(rightClick).perform();

        System.out.println(
                driver.findElement(By.id("rightClickMessage")).getText()
        );

        driver.quit();
    }
}
