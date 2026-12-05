package com.hybrid.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    //By putting reusable helper methods (typeText, click, jsClick, getText) here, every Page Object we build next will be half as long
    protected WebDriver driver;
    protected WebDriverWait wait;

    //locators
    private final By menuButton=By.id("react-burger-menu-btn");
    private final By logoutLink=By.id("logout_sidebar_link");

    //constructors
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //action methods
    protected void typeText(By locator,String text){
        WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }
    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
    protected void jsClick(By locator){
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();",element);
    }
    protected String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }
    protected boolean isDisplayed(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }}

    public void openSideMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(menuButton));
        try {
            jsClick(menuButton);
        } catch (StaleElementReferenceException e) {
            jsClick(menuButton);
        }
    }
    public void clickLogout() {
        openSideMenu();
        jsClick(logoutLink);
    }

}
