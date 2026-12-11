package com.bhargav;

import org.testng.annotations.*;

public class priority {
    @Test(priority = 1)
    public void testMethod(){
        System.out.println("Login Tested");
    }
    @Test(priority = 2)
    public void openChrome(){
        System.out.println("Chrome Browser opened");
    }
    @Test
    public void closeChrome(){
        System.out.println("Chrome Browser Closed");
    }
    @Test
    public void login()
    {
        System.out.println("Login Successful");
    }
    @Test(priority = -1)
    public void logout(){
        System.out.println("Logout Successful");
    }
}

