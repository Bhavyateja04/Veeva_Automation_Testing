package com.bhargav;

import org.testng.annotations.Test;

public class Grouping1 {
    @Test(groups = {"smoke"})
        public void Method1(){
            System.out.println("Method1");
    }
    @Test(groups = {"sanity"})
    public void Method2()
    {
        System.out.println("Method2");
    }
    @Test(groups ={"smoke"})
    public void Method3(){

    }
}
