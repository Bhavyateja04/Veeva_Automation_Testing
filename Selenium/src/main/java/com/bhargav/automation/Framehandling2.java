package com.bhargav.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Framehandling2 {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/nested_frames");
        driver.manage().window().maximize();
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-left");
        WebElement element=driver.findElement(By.tagName("body"));
        System.out.println(element.getText());
        driver.switchTo().parentFrame();
        driver.switchTo().frame("frame-middle");
        WebElement element1=driver.findElement(By.tagName("body"));
        System.out.println(element1.getText());
        driver.switchTo().parentFrame();
        driver.switchTo().frame("frame-right");
        WebElement element2=driver.findElement(By.tagName("body"));
        System.out.println(element2.getText());
        driver.switchTo().defaultContent();
        driver.switchTo().frame("frame-bottom");
        WebElement element3=driver.findElement(By.tagName("body"));
        System.out.println(element3.getText());
       driver.quit();
    }
}
