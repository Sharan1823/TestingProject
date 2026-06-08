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
import com.pages.LoginPage;

public class LoginPageTest {

    WebDriver driver;
    LoginPage login;

    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.get("file:C:/Users/shara/student-portal-testing-project/index.html");
        login = new LoginPage(driver);
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }


    @Test
    public void verifyTitle() throws InterruptedException{
        String title = login.getTitle();
        Assert.assertEquals(title, "Student Portal Login");
        Thread.sleep(3000);
    }


    @Test
    public void verifyuserplaceholde() throws InterruptedException{
        String value = login.getUsernamePlaceholder();
        Assert.assertEquals(value, "Enter username");
        Thread.sleep(3000);
    }


    @Test 
    public void verifypasswordplaceholder() throws InterruptedException{
        String value = login.getpasswordPlaceholder();
        Assert.assertEquals(value, "Enter password");
        Thread.sleep(3000);
    }

    @Test

    public void validateEmptyFields() throws InterruptedException{
        login.clickLogin();
        String value = login.getMessage();
        Assert.assertEquals(value, "Username is required");
        Thread.sleep(3000);
    }

    @Test

    public void Emptypassword() throws InterruptedException {
        login.enterUsername("student");
        login.clickLogin();
        String value = login.getMessage();
        Assert.assertEquals(value, "Password is required");
        Thread.sleep(3000);
    }

    @Test

    public void invalidusername() throws InterruptedException{
        login.enterUsername("student1");
        login.enterPassword("Student@123");
        login.clickLogin();
        String value= login.getMessage();
        Assert.assertEquals(value, "Invalid username");
        Thread.sleep(3000);
    }

    @Test

    public void invalidpassword() throws InterruptedException{
        login.enterUsername("student");
        login.enterPassword("Student@1234");
        login.clickLogin();
        String value = login.getMessage();
        Assert.assertEquals(value, "Invalid password");
        Thread.sleep(3000);
    }

     @Test
    public void validCredential() throws InterruptedException{
        login.enterUsername("student");
        login.enterPassword("Student@123");
        login.clickLogin();
        WebElement title =driver.findElement(By.id("appName"));
        Assert.assertEquals(title.getText(),"Student Portal");
        Thread.sleep(3000);
    }

}