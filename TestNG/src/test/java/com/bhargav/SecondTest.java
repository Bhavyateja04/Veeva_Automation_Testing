package com.bhargav;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SecondTest {
    @Test
    public void login(){
        System.out.println("Logged in successfully");
    }
    @Test
    public void register(){
        System.out.println("Register Succesfully");
    }
    @Test
    public void remove(){
        System.out.println("Removed account");
    }

}

