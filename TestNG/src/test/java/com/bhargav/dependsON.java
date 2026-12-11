package com.bhargav;

import org.testng.annotations.*;

public class dependsON {
    @Test(dependsOnMethods = "openChrome")
    public void testMethod(){
        System.out.println("Login Tested");
    }
    @Test()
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
    @Test(dependsOnMethods = "login")
    public void logout(){
        System.out.println("Logout Successful");
    }
}

