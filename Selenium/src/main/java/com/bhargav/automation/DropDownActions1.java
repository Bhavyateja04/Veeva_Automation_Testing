
package com.bhargav.automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownActions1{

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

//        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/dropdown");

        // Locate dropdown
        WebElement dropdown =
                driver.findElement(By.id("dropdown"));

        // Create Select object
        Select select = new Select(dropdown);

        // Select using visible text
        select.selectByVisibleText("Option 1");

        System.out.println("Selected: " +
                select.getFirstSelectedOption().getText());

        // Select using value
        select.selectByValue("2");

        System.out.println("Selected: " +
                select.getFirstSelectedOption().getText());

        // Select using index
        select.selectByIndex(1);

        System.out.println("Selected: " +
                select.getFirstSelectedOption().getText());

        List<WebElement> options = select.getOptions();

        System.out.println("Total options: " + options.size());

        for (WebElement option : options) {
            System.out.println(option.getText());
        }

        System.out.println("Multiple selection: " +
                select.isMultiple());

        driver.quit();
    }
}
