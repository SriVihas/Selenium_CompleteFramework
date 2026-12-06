package com.hybrid.ui;

import com.hybrid.base.BaseTest;
import com.hybrid.pages.SauceLoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UI_TC01_LoginTest extends BaseTest {
    SauceLoginPage sp;
    @Test(description = "UI-TC01: Verify valid login redirects to Inventory page")
    public void testValidLogin() {
         sp=new SauceLoginPage(driver);
        sp.login("standard_user11","secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory.html"));
    }

    @Test(description = "UI-TC02: Verify locked out user error message")
    public void testLockedOutUserLogin() {

        sp=new SauceLoginPage(driver);
        sp.login("locked_out_user","secret_sauce");
        String actualError=sp.getErrorMessage();
        Assert.assertTrue(actualError.contains("Sorry, this user has been locked out."),
                "Expected locked out error message!");
    }
}
