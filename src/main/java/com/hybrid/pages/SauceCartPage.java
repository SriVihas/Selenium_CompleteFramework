package com.hybrid.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SauceCartPage extends BasePage{

    public SauceCartPage(WebDriver driver){
        super(driver);
    }

    private final By cartItems           = By.className("cart_item");
    private final By removeBackpackBtn   = By.id("remove-sauce-labs-backpack");
    private final By continueShoppingBtn = By.id("continue-shopping");
    private final By checkoutBtn         = By.id("checkout");

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }
    public void removeBackpack() {
        jsClick(removeBackpackBtn);
    }

    public void clickContinueShopping() {
        jsClick(continueShoppingBtn);
        wait.until(ExpectedConditions.urlContains("/inventory.html"));
    }
    public void clickCheckout() {
        jsClick(checkoutBtn);
        wait.until(ExpectedConditions.urlContains("/checkout-step-one.html"));
    }
}
