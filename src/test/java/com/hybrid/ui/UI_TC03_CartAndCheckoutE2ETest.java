package com.hybrid.ui;

import com.hybrid.base.BaseTest;
import com.hybrid.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UI_TC03_CartAndCheckoutE2ETest extends BaseTest {
    @Test(description = "UI-TC05: Verify removing item from cart updates badge and navigates back")
    public void testCartRemovalAndContinueShopping() {
        SauceLoginPage loginPage = new SauceLoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        SauceInventoryPage inventoryPage = new SauceInventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();
        inventoryPage.goToCart();
        SauceCartPage cartPage = new SauceCartPage(driver);
        Assert.assertEquals(cartPage.getCartItemCount(), 2);
        cartPage.removeBackpack();
        Assert.assertEquals(cartPage.getCartItemCount(), 1);
        cartPage.clickContinueShopping();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");
    }

    @Test(description = "UI-TC06: Complete End-to-End Order Checkout and Logout Flow")
    public void testCompleteEndToEndOrderFlow() {
        SauceLoginPage loginPage = new SauceLoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        SauceInventoryPage inventoryPage = new SauceInventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();
        inventoryPage.goToCart();
        SauceCartPage cartPage = new SauceCartPage(driver);
        Assert.assertEquals(cartPage.getCartItemCount(), 2);
        cartPage.clickCheckout();
        SauceCheckoutStepOnePage stepOnePage=new SauceCheckoutStepOnePage(driver);
        stepOnePage.fillShippingInfo("fjgi","jfiro","034940");
        SauceCheckoutStepTwoPage stepTwoPage=new SauceCheckoutStepTwoPage(driver);
        double subtotal = stepTwoPage.getItemSubtotal();
        double tax      = stepTwoPage.getTaxAmount();
        double total    = stepTwoPage.getTotalAmount();
        Assert.assertEquals(total, subtotal + tax, 0.01, "Total should equal Subtotal + Tax!");
        stepTwoPage.clickFinish();
        SauceCheckoutCompletePage completePage = new SauceCheckoutCompletePage(driver);
        Assert.assertEquals(completePage.getCompleteHeaderText(), "Thank you for your order!");
        completePage.clickBackHome();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        System.out.println(driver.getCurrentUrl());
        inventoryPage.clickLogout();
        System.out.println(driver.getCurrentUrl());
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));


    }
}
