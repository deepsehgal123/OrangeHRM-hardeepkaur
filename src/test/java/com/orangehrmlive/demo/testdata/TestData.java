package com.orangehrmlive.demo.testdata;

import org.testng.annotations.DataProvider;


public class TestData {

    @DataProvider(name = "credentials")
    public Object[][] getData() {
        Object[][] data = new Object[][]{
                {"prime456@gmail.com", "test456"},
                {"prime789@gmail.com", "test789"}
        };
        return data;
    }
}