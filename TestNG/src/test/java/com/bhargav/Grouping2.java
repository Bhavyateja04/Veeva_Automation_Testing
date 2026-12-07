package com.bhargav;

import org.testng.annotations.Test;

public class Grouping2 {

    @Test(groups = {"sanity"})
    public void paymentTest() {
        System.out.println("Payment Test");
    }

    @Test(groups = {"regression"})
    public void refundTest() {
        System.out.println("Refund Test");
    }
}