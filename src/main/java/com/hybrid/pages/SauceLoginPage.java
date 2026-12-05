package com.hybrid.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SauceLoginPage extends BasePage{
   private final By usernameField=By.id("user-name");
    private final By passwordField=By.id("password");
    private final By loginButton=By.id("login-button");
    private final By errorMessage=By.cssSelector("h3[data-test='error']");

    public SauceLoginPage(WebDriver driver){
        super(driver);

    }

    public void login(String username,String password){
        typeText(usernameField,username);
        typeText(passwordField,password);
        click(loginButton);
    }
    public String getErrorMessage() {
        return getText(errorMessage);
    }

}
