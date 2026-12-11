package com.bhargav;

import org.testng.annotations.*;

public class Annotations {
        @Test
                public void testMethod(){
            System.out.println("Login Tested");
        }
        @BeforeClass
    public void openChrome(){
            System.out.println("Chrome Browser opened");
        }
        @AfterClass
    public void closeChrome(){
            System.out.println("Chrome Browser Closed");
        }
        @BeforeMethod
    public void login()
        {
            System.out.println("Login Successful");
        }
        @AfterMethod
    public void logout(){
            System.out.println("Logout Successful");
        }
}

