package com.bhargav;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.asserts.SoftAssert;

public class AseertTask {
    SoftAssert soft=new SoftAssert();
    @Test
    public void title(){
        System.out.println("Starting the test");
    }@Test
    public void check(){
        soft.assertEquals(1,2);
        System.out.println("Test is completed");

    }
    @Test
    public void Test2(){
        System.out.println("Middle Test");
    }
    @Test
    public void check1(){
        System.out.println("Check1");
        soft.assertTrue(true);

    }
    @Test
    public void EndTest(){
        System.out.println("Test Ended");
        soft.assertAll();
    }

}