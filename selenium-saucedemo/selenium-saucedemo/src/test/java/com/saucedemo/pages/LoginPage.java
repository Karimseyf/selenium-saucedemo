package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        type(By.id("user-name"), username);
        type(By.id("password"), password);
        click(By.id("login-button"));
    }

    public String errorMessage() {
        return text(By.cssSelector("[data-test='error']"));
    }
}
