package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseClass;

public class LoginTest extends BaseClass {

    @BeforeMethod
    public void start() {
        setup();
    }

    @Test
    public void openWebsiteTest() {
        System.out.println("Website opened successfully");
    }

    @AfterMethod
    public void close() {
        tearDown();
    }
}