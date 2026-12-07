package com.bhargav.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class ScreenshotTask {

    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");

        // Convert WebDriver into TakesScreenshot
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        // Capture screenshot
        File source = screenshot.getScreenshotAs(OutputType.FILE);

        // Specify destination
        File destination = new File("login-page.png");

        // Save screenshot
        Files.copy(source.toPath(), destination.toPath());

        System.out.println("Screenshot captured successfully!");

        driver.quit();
    }
}