////package com.bhargav;
////import org.openqa.selenium.WebDriver;
////import org.openqa.selenium.chrome.ChromeDriver;
////import org.openqa.selenium.edge.EdgeDriver;
////import org.openqa.selenium.firefox.FirefoxDriver;
////import java.util.ArrayList;
////import java.util.List;
////
////public class App {
////
////    static WebDriver driver;
////    static List<WebDriver> allDrivers = new ArrayList<>();
////
////    public static void main(String[] args) throws InterruptedException {
////        anjineya();
////    }
////
////    static void anjineya() throws InterruptedException {
////
////        driver = new ChromeDriver();
////        allDrivers.add(driver);
////
////        driver.get("https://maya.adityauniversity.in/");
////        driver.manage().window().maximize();
////
////        Thread.sleep(3000);
////
////        veera();
////        kan();
////        ram();
////    }
////
////    static void veera() throws InterruptedException {
////
////        driver = new EdgeDriver();
////        allDrivers.add(driver);
////
////        driver.get("https://maya.adityauniversity.in/");
////        driver.manage().window().maximize();
////
////        Thread.sleep(3000);
////    }
////
////    static void kan() throws InterruptedException {
////
////        driver = new FirefoxDriver();
////        allDrivers.add(driver);
////
////        driver.get("https://maya.adityauniversity.in/");
////        driver.manage().window().maximize();
////
////        Thread.sleep(3000);
////    }
////
////    static void ram() {
////
////        for (WebDriver d : allDrivers) {
////            d.quit();
////        }
////
////        allDrivers.clear();
////    }
////}
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//public class App {
//
//    public static void main(String[] args) throws InterruptedException {
//
//        // Setup ChromeDriver
//        WebDriverManager.chromedriver().setup();
//
//        // Open Chrome browser
//        WebDriver driver = new ChromeDriver();
//
//        // Maximize browser
//        driver.manage().window().maximize();
//
//        // Open Maya website
//        driver.get("https://maya.adityauniversity.in/");
//
//        Thread.sleep(3000);
//
//        System.out.println("CSS SELECTOR LOCATORS");
//        System.out.println("#username");
//        System.out.println(".login-field");
//        System.out.println("input[name='username']");
//        System.out.println("input[id^='user']");
//        System.out.println("input[id$='name']");
//        System.out.println("input[id*='user']");
//
//        System.out.println("\nXPATH LOCATORS");
//        System.out.println("//input[@id='username']");
//        System.out.println("//input[@name='password']");
//        System.out.println("//a[text()='My Maya']");
//        System.out.println("//input[@id='username' and @type='text']");
//        System.out.println("(//a[text()='My Maya'])[1]");
//
//        System.out.println("\nWebsite Title: " + driver.getTitle());
//
//        // Close browser
//        driver.quit();
//    }
//}

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class App {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");

        System.out.println("Page Title: " + driver.getTitle());

        driver.quit();
    }
}
