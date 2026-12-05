package com.hybrid.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SauceCheckoutCompletePage extends BasePage {
public SauceCheckoutCompletePage(WebDriver driver) {
        super(driver);
    }
    private final By completeHeader = By.className("complete-header");
    private final By backHomeBtn    = By.id("back-to-products");

    public String getCompleteHeaderText() {
        return getText(completeHeader);
    }
    public void clickBackHome() {
        jsClick(backHomeBtn);
        wait.until(ExpectedConditions.urlContains("/inventory.html"));
    }
}
