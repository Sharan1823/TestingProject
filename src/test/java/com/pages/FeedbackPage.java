package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FeedbackPage {
    WebDriver driver;

    By StudentNameField = By.id("studentName");
    By RatingField = By.id("rating");
    By CommentsField = By.id("comments");
    By checkbox = By.id("confirm");
    By submitButton = By.id("submitBtn");

    public FeedbackPage(WebDriver driver) {
        this.driver = driver;
    }


    public void enterStudentName(String name){
        driver.findElement(StudentNameField).sendKeys(name);
    }

    public String getMessage() {
        driver.findElement(submitButton).click();
        return driver.findElement(By.id("message")).getText();
    }

    public String getStudentNamePlaceholder(){
        return driver.findElement(StudentNameField).getAttribute("placeholder");
    }

    public String getCommentsPlaceholder(){
        return driver.findElement(CommentsField).getAttribute("placeholder");
    }

    
    public void enterRating(String rating){
        driver.findElement(RatingField).sendKeys(rating);
    }

    public void enterComments(String comments){
        driver.findElement(CommentsField).sendKeys(comments);
    }

    public void clickCheckbox(){
        driver.findElement(checkbox).click();
    }

    public void clickSubmit(){
        driver.findElement(submitButton).click();
    }
}