package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void completePurchase() {
        new LoginPage(driver).login("standard_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);
        products.addBackpack();
        Assert.assertEquals(products.cartCount(), "1");
        products.openCart();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.startCheckout();
        checkout.fillInfo("Test", "User", "12345");
        checkout.finish();
        Assert.assertEquals(checkout.confirmation(), "Thank you for your order!");
    }
}
