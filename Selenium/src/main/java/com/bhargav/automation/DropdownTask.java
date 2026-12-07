
package com.bhargav.automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownTask {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/dropdown");

        WebElement dropdown =
                driver.findElement(By.id("dropdown"));

        Select select = new Select(dropdown);

        System.out.println(
                "Multiple selection: " + select.isMultiple()
        );

        // Print all available options
        List<WebElement> options = select.getOptions();

        System.out.println("Available options:");

        for (WebElement option : options) {
            System.out.println(option.getText());
        }

        // Select Option 2
        select.selectByIndex(2);

        System.out.println(
                "Selected Option: " +
                        select.getFirstSelectedOption().getText()
        );

        // Select Option 1
        select.selectByIndex(1);

        System.out.println(
                "Selected Option: " +
                        select.getFirstSelectedOption().getText()
        );

        driver.quit();
    }
}
