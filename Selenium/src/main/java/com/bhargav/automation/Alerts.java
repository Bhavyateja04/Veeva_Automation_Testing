package com.bhargav.automation;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts?utm_source=chatgpt.com");
        WebElement element=driver.findElement(By.xpath("//button[@onclick='jsAlert()']"));
        element.click();
        Alert alert=driver.switchTo().alert();
        System.out.println(alert.getText());
        alert.accept();
        WebElement element1=driver.findElement(By.xpath("//button[@onclick='jsConfirm()']"));
        element1.click();
        Alert alert1=driver.switchTo().alert();
        System.out.println(alert1.getText());
        alert1.dismiss();
        WebElement element2=driver.findElement(By.xpath("//button[@onclick='jsPrompt()']"));
        element2.click();
        Alert alert2=driver.switchTo().alert();
        System.out.println(alert2.getText());
        alert2.sendKeys("Bhargav");
        alert2.accept();
        driver.quit();
    }
}
