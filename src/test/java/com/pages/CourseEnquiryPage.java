package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CourseEnquiryPage {
    WebDriver driver;

    By PageTitle = By.id("pageTitle");
    By StudentNameField = By.id("studentName");
    By EmailField = By.id("email");
    By MobileNumberField = By.id("mobile");
    By CourseField = By.id("course");
    By submitButton = By.id("submitBtn");

    public CourseEnquiryPage(WebDriver driver) {
        this.driver = driver;
    }


    public String getTitle(){
        return driver.findElement(PageTitle).getText();
    }

    public String getStudentNamePlaceholder(){
        return driver.findElement(StudentNameField).getAttribute("placeholder");
    }

    public String getEmailPlaceholder(){
        return driver.findElement(EmailField).getAttribute("placeholder");
    }

    public String getMobileNumberPlaceholder(){
        return driver.findElement(MobileNumberField).getAttribute("placeholder");
    }

    public void clickSubmit(){
        driver.findElement(submitButton).click();
    }

    public void enterStudentName(String name){
        driver.findElement(StudentNameField).sendKeys(name);
    }

    public void enterEmail(String email){
        driver.findElement(EmailField).sendKeys(email);
    }

    public void enterMobileNumber(String mobile){
        driver.findElement(MobileNumberField).sendKeys(mobile);
    }

    public void enterCourse(String course){
        driver.findElement(CourseField).sendKeys(course);
    }


    public String getMessage() {
        driver.findElement(submitButton).click();
        return driver.findElement(By.id("message")).getText();
    }

}
