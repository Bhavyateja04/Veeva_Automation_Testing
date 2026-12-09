
package com.bhargav;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstTest {

    @Test(priority = 1)
    public void loginTest() {
        System.out.println("Login successful");
    }

    @Test(dependsOnMethods = {"loginTest"})
    public void searchProductTest() {
        System.out.println("Product searched");
    }

    @Test(dependsOnMethods = {"searchProductTest"})
    public void addToCartTest() {
        System.out.println("Product added to cart");

    }

    @Test(dependsOnMethods = {"addToCartTest"})
    public void paymentTest() {
        System.out.println("Payment successful");
    }
}
