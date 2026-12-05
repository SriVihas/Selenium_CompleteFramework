package com.hybrid.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class SauceInventoryPage extends BasePage{

    public SauceInventoryPage(WebDriver driver){
        super(driver);
    }

    private final By cartIcon = By.className("shopping_cart_link");
    private final By sortDropdown = By.className("product_sort_container");
    private final By productNames = By.className("inventory_item_name");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By addBackpackButton    = By.id("add-to-cart-sauce-labs-backpack");
    private final By removeBackpackButton = By.id("remove-sauce-labs-backpack");
    private final By addBikeLightButton   = By.id("add-to-cart-sauce-labs-bike-light");

    public void addBackpackToCart() {
        jsClick(addBackpackButton);
    }

    public void addBikeLightToCart() {
        jsClick(addBikeLightButton);
    }
    public void removeBackpack(){
        jsClick(removeBackpackButton);
    }
    public boolean isBackpackRemoveButtonDisplayed() {
        return isDisplayed(removeBackpackButton);
    }

    public void goToCart() {
        jsClick(cartIcon);
        wait.until(ExpectedConditions.urlContains("/cart.html"));
    }
    public String getCartBadgeCount() {
        return getText(cartBadge);
    }
    public List<String> getAllProductNames(){
        List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames));
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {
            names.add(el.getText());
        }
        return names;
    }

    public void selectSortOption(String value) {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        new Select(dropdown).selectByValue(value);
    }
}
