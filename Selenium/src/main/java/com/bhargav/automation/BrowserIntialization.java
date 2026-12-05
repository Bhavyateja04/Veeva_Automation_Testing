package com.bhargav.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.SQLOutput;

public class BrowserIntialization {
    public static void main(String[] args){
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.youtube.com/");
        System.out.println("The title: "+driver.getTitle());
        driver.quit();
    }
}
