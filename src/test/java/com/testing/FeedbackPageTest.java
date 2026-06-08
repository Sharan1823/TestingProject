package com.testing;

import java.beans.Transient;
import java.nio.channels.SelectionKey;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.google.common.base.Equivalence;
import com.pages.FeedbackPage;
import com.pages.LoginPage;

public class FeedbackPageTest {

    WebDriver driver;
    FeedbackPage feedback;

    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.get("file:///C:/Users/shara/student-portal-testing-project/feedback.html");
        feedback = new FeedbackPage(driver);
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

    @Test
    public void verifyTitle() throws InterruptedException{
        String title = driver.getTitle();
        Assert.assertEquals(title, "Student Feedback");
        Thread.sleep(3000);
    }

    @Test
    public void verifyStudentNamePlaceholder() throws InterruptedException{
        String value = feedback.getStudentNamePlaceholder();
        Assert.assertEquals(value, "Enter student name");
        Thread.sleep(3000);         
    }

    @Test 
    public void verifyCommentsPlaceholder() throws InterruptedException{
        String value = feedback.getCommentsPlaceholder();
        Assert.assertEquals(value, "Enter your comments");
        Thread.sleep(3000);
    }

    @Test 
    public void validateEmptyFields() throws InterruptedException{
        feedback.clickSubmit();
        String value = feedback.getMessage();
        Assert.assertEquals(value, "Student name is required");
        Thread.sleep(3000);
    }

    @Test 
    public void verifyEmptyRating() throws InterruptedException{
        feedback.enterStudentName("John Doe");
        feedback.clickSubmit();
        String value = feedback.getMessage();
        Assert.assertEquals(value, "Rating is required");
        Thread.sleep(3000);
    }

    @Test 
    public void verifyShortComments() throws InterruptedException{
        feedback.enterStudentName("John Doe");
        WebElement value = driver.findElement(By.id("rating"));
        Select option = new Select(value);
        option.selectByValue("Good");
        feedback.enterComments("Good");
        feedback.clickSubmit();
        String value1 = feedback.getMessage();
        Assert.assertEquals(value1, "Comments should be minimum 10 characters");
        Thread.sleep(3000);
    }

    @Test
    public void verifyCheckbox() throws InterruptedException{
        feedback.enterStudentName("John Doe");
        WebElement value = driver.findElement(By.id("rating"));
        Select option = new Select(value);
        option.selectByValue("Good");
        feedback.enterComments("This is a good course");
        feedback.clickSubmit();
        String value1 = feedback.getMessage();
        Assert.assertEquals(value1, "Please confirm your feedback");
        Thread.sleep(3000);
    }

    @Test 
    public void verifySuccessfulSubmission() throws InterruptedException{ 
        feedback.enterStudentName("John Doe");
        WebElement value = driver.findElement(By.id("rating"));
        Select option = new Select(value);
        option.selectByValue("Good");
        feedback.enterComments("This is a good course");
        feedback.clickCheckbox();
        feedback.clickSubmit();
        String value1 = feedback.getMessage();
        Assert.assertEquals(value1, "Feedback submitted successfully");
        Thread.sleep(3000);
    }

}