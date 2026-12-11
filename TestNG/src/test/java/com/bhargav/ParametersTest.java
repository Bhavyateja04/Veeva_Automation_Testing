package com.bhargav;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersTest {
    @Test
    @Parameters({"username","password"})
    public void login(String username,String password){
        System.out.println("username"+ username);
        System.out.println("Password"+password);
        System.out.println("credentials are correct");
    }
    @Test
    public void register(){
        System.out.println("Register Successfull");
    }
}
