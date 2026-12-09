package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtons {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/radio_buttons");
        WebElement element=driver.findElement(By.cssSelector("input[type='radio'][value='blue']"));
        element.click();
        System.out.println(element.isSelected());
    }
}
