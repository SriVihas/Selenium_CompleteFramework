package com.hybrid.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SauceCheckoutStepOnePage extends BasePage{
    public SauceCheckoutStepOnePage(WebDriver driver){
        super(driver);
    }
    private final By firstNameField  = By.id("first-name");
    private final By lastNameField   = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueBtn     = By.id("continue");
    private final By errorMsg = By.cssSelector("h3[data-test='error']");
    private final By cancelBtn=By.id("cancel");

    public void fillShippingInfo(String firstName, String lastName, String postalCode) {
        typeText(firstNameField, firstName);
        typeText(lastNameField, lastName);
        typeText(postalCodeField, postalCode);
        jsClick(continueBtn);
        wait.until(ExpectedConditions.urlContains("/checkout-step-two.html"));
    }
    public void fillShippingInfoWithoutPostal(String firstName, String lastName) {
        typeText(firstNameField, firstName);
        typeText(lastNameField, lastName);
        jsClick(continueBtn);
    }
    public String getErrorMsg(){
        return getText(errorMsg);
    }
    public void clickCancel(){
        jsClick(cancelBtn);
        wait.until(ExpectedConditions.urlContains("/cart.html"));
    }
    public void clickContinue(){
        jsClick(continueBtn);
    }
}
