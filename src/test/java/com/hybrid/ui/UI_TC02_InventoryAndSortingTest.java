package com.hybrid.ui;
import com.hybrid.pages.SauceInventoryPage;
import com.hybrid.pages.SauceLoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.hybrid.base.BaseTest;

public class UI_TC02_InventoryAndSortingTest extends BaseTest {
    SauceLoginPage loginPage;
    SauceInventoryPage inventoryPage;
    @Test(description = "UI-TC03: Verify adding items to cart updates badge count")
    public void testAddItemsAndBadgeCount() {
        loginPage=new SauceLoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage = new SauceInventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "2",
                "Cart badge should display 2 items!");
    }

    @Test(description = "UI-TC04: Verify product sorting Z to A")
    public void testProductSortingDescending() {
        loginPage=new SauceLoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage = new SauceInventoryPage(driver);
        inventoryPage.selectSortOption("za");
        List<String> actualNames = inventoryPage.getAllProductNames();
        List<String> expectedSorted = new ArrayList<>(actualNames);
        expectedSorted.sort(Collections.reverseOrder());
        Assert.assertEquals(actualNames,expectedSorted);

    }

}
