package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String title() {
        return text(By.className("title"));
    }

    public void addBackpack() {
        click(By.id("add-to-cart-sauce-labs-backpack"));
    }

    public String cartCount() {
        return text(By.className("shopping_cart_badge"));
    }

    public void openCart() {
        click(By.className("shopping_cart_link"));
    }
}
