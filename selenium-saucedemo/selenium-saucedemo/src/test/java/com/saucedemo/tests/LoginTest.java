package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        Assert.assertEquals(new ProductsPage(driver).title(), "Products");
    }

    @DataProvider
    public Object[][] invalidLogins() {
        return new Object[][]{
                {"standard_user", "wrong_pass", "do not match"},
                {"locked_out_user", "secret_sauce", "locked out"},
                {"", "secret_sauce", "Username is required"},
                {"standard_user", "", "Password is required"}
        };
    }

    @Test(dataProvider = "invalidLogins")
    public void invalidLogin(String user, String password, String expected) {
        LoginPage page = new LoginPage(driver);
        page.login(user, password);
        Assert.assertTrue(page.errorMessage().contains(expected));
    }
}
