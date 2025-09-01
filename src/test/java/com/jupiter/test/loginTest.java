package com.jupiter.test;
import com.jupiter.base.baseTest;
import com.jupiter.pages.*;
import org.testng.annotations.Test;

public class loginTest extends baseTest {

    @Test
    public void testValidLogin() {
        loginPage login = new loginPage();
        login.loginPage(driver);
        basePage base = new basePage();
        base.loginPage(driver);

        base.sendKeys(login.usernameField, "standard_user");
        base.sendKeys(login.passwordField, "secret_sauce");
        base.clickElement(login.loginButton);
        try {
            Thread.sleep(2000); // Just for demo purposes, replace with proper wait
        } catch (InterruptedException e) {  
            e.printStackTrace();
        }
    }
}