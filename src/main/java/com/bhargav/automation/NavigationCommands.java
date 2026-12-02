package com.bhargav.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationCommands {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // Open Google
        driver.get("https://www.google.com");

        Thread.sleep(2000);

        // Navigate to YouTube
        driver.navigate().to("https://www.youtube.com");

        Thread.sleep(2000);

        // Go back to Google
        driver.navigate().back();

        Thread.sleep(2000);

        // Go forward to YouTube
        driver.navigate().forward();

        Thread.sleep(2000);

        // Refresh the page
        driver.navigate().refresh();

        Thread.sleep(2000);

        // Close browser
        driver.quit();
    }
}