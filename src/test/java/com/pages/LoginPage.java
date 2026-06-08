package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    By pageTitle = By.id("pageTitle");
    By usernameField = By.id("username");
    By passwordField = By.id("password");
    By loginButton = By.id("loginBtn");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username){
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password){
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin(){
        driver.findElement(loginButton).click();
    }

    public String getMessage() {
        return driver.findElement(By.id("message")).getText();
    }

    public String getTitle(){
        driver.findElement(pageTitle).getText();
        return driver.findElement(pageTitle).getText();
    }

    public String getUsernamePlaceholder(){
        return driver.findElement(usernameField).getAttribute("placeholder");
    }

    public String getpasswordPlaceholder(){
        return driver.findElement(passwordField).getAttribute("placeholder");
    }
} 