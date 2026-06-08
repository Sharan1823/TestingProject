package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FeeCalculatorPage {
    WebDriver driver;

    By PageTitle = By.id("pageTitle");
    By courseField = By.id("course");
    By DiscountPercentageField = By.id("discount");
    By calculateButton = By.id("calculateBtn");

    public FeeCalculatorPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterCourse(String course){
        driver.findElement(courseField).sendKeys(course);
    }

    public void enterDiscountPercentage(String discount){
        driver.findElement(DiscountPercentageField).sendKeys(discount);
    }

    public void clickCalculate(){
        driver.findElement(calculateButton).click();
    }

    public String getMessage() {
        driver.findElement(calculateButton).click();
        return driver.findElement(By.id("message")).getText();
    }

    public String getMessage1() {
        driver.findElement(calculateButton).click();
        return driver.findElement(By.id("result")).getText();
    }

    public String getTitle(){
        driver.findElement(PageTitle).getText();
        return driver.findElement(PageTitle).getText();
    }

    public String getdiscountPlaceholder(){
        return driver.findElement(DiscountPercentageField).getAttribute("placeholder");
    }

}
