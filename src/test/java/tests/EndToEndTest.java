package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.*;

public class EndToEndTest extends BaseClass {

    LoginPage login;
    ProductPage product;
    CartPage cart;
    CheckoutPage checkout;
    LogoutPage logout;

    @BeforeMethod
    public void start() {
        setup();
        login = new LoginPage(driver);
        product = new ProductPage(driver);
        cart = new CartPage(driver);
        checkout = new CheckoutPage(driver);
        logout = new LogoutPage(driver);
    }

    @Test
    public void completeFlow() throws InterruptedException {

        login.login("standard_user", "secret_sauce");
        System.out.println("Logged in successfully");
        waitFor5Seconds();

        product.addProduct();
        System.out.println("Product add button clicked");
        waitFor5Seconds();

        product.openCart();
        System.out.println("Cart opened");
        waitFor5Seconds();

        cart.clickCheckout();
        System.out.println("Checkout clicked");
        waitFor5Seconds();

        checkout.completeCheckout();
        System.out.println("Checkout completed");
        waitFor5Seconds();

        logout.logout();
        System.out.println("Logged out successfully");
        waitFor5Seconds();

        System.out.println("End to End Test Completed Successfully");
    }
    @AfterMethod
    public void close() {
        tearDown();
    }
}