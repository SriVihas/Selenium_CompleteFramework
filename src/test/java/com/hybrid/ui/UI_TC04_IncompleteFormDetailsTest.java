package com.hybrid.ui;

import com.hybrid.base.BaseTest;
import com.hybrid.pages.SauceCartPage;
import com.hybrid.pages.SauceCheckoutStepOnePage;
import com.hybrid.pages.SauceInventoryPage;
import com.hybrid.pages.SauceLoginPage;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UI_TC04_IncompleteFormDetailsTest extends BaseTest {
    private SauceCheckoutStepOnePage navigateToCheckoutStepOne() {
        SauceLoginPage loginPage = new SauceLoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        SauceInventoryPage inventoryPage = new SauceInventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();
        inventoryPage.goToCart();

        SauceCartPage cartPage = new SauceCartPage(driver);
        Assert.assertEquals(cartPage.getCartItemCount(), 2);
        cartPage.clickCheckout();

        return new SauceCheckoutStepOnePage(driver);
    }
@Test(description = "without any details click continue")
    public void testIncompleteCheckout(){
    SauceCheckoutStepOnePage stepOnePage=navigateToCheckoutStepOne();
    stepOnePage.clickContinue();
    String error=stepOnePage.getErrorMsg();
    Assert.assertEquals(error, "Error: First Name is required");
    stepOnePage.clickCancel();
    Assert.assertTrue(driver.getCurrentUrl().contains("/cart.html"), "Should return to Cart page!");
}
    @Test(description = "without any zipcode click continue")
    public void testIncompletePostalCheckout(){
        SauceCheckoutStepOnePage stepOnePage=navigateToCheckoutStepOne();
        stepOnePage.fillShippingInfoWithoutPostal("asdr","asjdasdk");
        String error=stepOnePage.getErrorMsg();
        Assert.assertEquals(error,"Error: Postal Code is required");
        System.out.println(error);
        stepOnePage.clickCancel();
    }
}
