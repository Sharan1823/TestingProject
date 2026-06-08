package com.testing;


import java.beans.Transient;
import java.nio.channels.SelectionKey;
import java.text.Collator;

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
import com.pages.CourseEnquiryPage;
import com.pages.FeeCalculatorPage;
import com.pages.FeedbackPage;
import com.pages.LoginPage;

public class CourseEnquiryPageTest {

    WebDriver driver;
    CourseEnquiryPage enquiry;

    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.get("file:///C:/Users/shara/student-portal-testing-project/course-enquiry.html");
        enquiry = new CourseEnquiryPage(driver);
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

    @Test
    public void verifyTitle() throws InterruptedException{
        String title = driver.getTitle();
        Assert.assertEquals(title, "Course Enquiry");
        Thread.sleep(3000);
    }

    @Test
    public void verifyStudentNamePlaceholder() throws InterruptedException{
        String value = enquiry.getStudentNamePlaceholder();
        Assert.assertEquals(value, "Enter student name");
        Thread.sleep(3000);
    }

    @Test
    public void verifyEmailPlaceholder() throws InterruptedException{
        String value = enquiry.getEmailPlaceholder();
        Assert.assertEquals(value, "Enter email");
        Thread.sleep(3000);
    }

    @Test
    public void verifyMobileNumberPlaceholder() throws InterruptedException{
        String value = enquiry.getMobileNumberPlaceholder();
        Assert.assertEquals(value, "Enter mobile number");
        Thread.sleep(3000);
    }

    @Test
    public void validateEmptyFields() throws InterruptedException{
        enquiry.clickSubmit();
        String value = enquiry.getMessage();
        Assert.assertEquals(value, "Student name is required");
        Thread.sleep(3000);
    }

    @Test
    public void verifyEmptyEmail() throws InterruptedException{
        enquiry.enterStudentName("John Doe");
        enquiry.clickSubmit();
        String value = enquiry.getMessage();
        Assert.assertEquals(value, "Email is required");
        Thread.sleep(3000);
    }

    @Test
    public void verifyInvalidEmail() throws InterruptedException{
        enquiry.enterStudentName("John Doe");
        enquiry.enterEmail("john.doeexample.com");
        enquiry.clickSubmit();
        String value = enquiry.getMessage();
        Assert.assertEquals(value, "Invalid email format");
        Thread.sleep(3000);
    }

    @Test
    public void verifyInvalidMobileNumber() throws InterruptedException{
        enquiry.enterStudentName("John Doe");
        enquiry.enterEmail("john.doe@example.com");
        enquiry.enterMobileNumber("123");
        enquiry.clickSubmit();
        String value = enquiry.getMessage();
        Assert.assertEquals(value, "Mobile number should be exactly 10 digits");
        Thread.sleep(3000);
    }

    @Test
    public void verifyEmptyCourse() throws InterruptedException{
        enquiry.enterStudentName("John Doe");
        enquiry.enterEmail("john.doe@example.com");
        enquiry.enterMobileNumber("1234567890");
        enquiry.clickSubmit();
        String value = enquiry.getMessage();
        Assert.assertEquals(value, "Course is required");
        Thread.sleep(3000);
    }

    @Test
    public void verifyEmptyLearningMode() throws InterruptedException{
        enquiry.enterStudentName("John Doe");
        enquiry.enterEmail("john.doe@example.com");
        enquiry.enterMobileNumber("1234567890");
        WebElement value = driver.findElement(By.id("course"));
        Select option = new Select(value);
        option.selectByValue("Java Full Stack");
        enquiry.clickSubmit();
        String value1 = enquiry.getMessage();
        Assert.assertEquals(value1, "Learning mode is required");
        Thread.sleep(3000);
    }

    @Test
    public void verifySuccessfulSubmission() throws InterruptedException{
        enquiry.enterStudentName("John Doe");
        enquiry.enterEmail("john.doe@example.com");
        enquiry.enterMobileNumber("1234567890");
        WebElement value = driver.findElement(By.id("course"));
        Select option = new Select(value);
        option.selectByValue("Java Full Stack");
        driver.findElement(By.id("online")).click();
        String value1 = enquiry.getMessage();
        Assert.assertEquals(value1, "Course enquiry submitted successfully");
        Thread.sleep(3000);
    }

}

