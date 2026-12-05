package com.hybrid.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SauceCheckoutStepTwoPage extends BasePage{
    public SauceCheckoutStepTwoPage(WebDriver driver){
        super(driver);
    }
    private final By subtotalLabel = By.className("summary_subtotal_label");
    private final By taxLabel      = By.className("summary_tax_label");
    private final By totalLabel    = By.className("summary_total_label");
    private final By finishBtn     = By.id("finish");

    public void clickFinish() {
        jsClick(finishBtn);
        wait.until(ExpectedConditions.urlContains("/checkout-complete.html"));
    }
    public double parseAmount(By locator){
        String text=getText(locator);
        String numericPart=text.replaceAll("[^0-9.]","");
        return Double.parseDouble(numericPart);


    }
    public double getItemSubtotal() {
        return parseAmount(subtotalLabel);
    }

    public double getTaxAmount() {
        return parseAmount(taxLabel);
    }

    public double getTotalAmount() {
        return parseAmount(totalLabel);
    }
}
