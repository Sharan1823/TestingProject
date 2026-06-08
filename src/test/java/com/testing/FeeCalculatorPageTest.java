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
import com.pages.FeeCalculatorPage;
import com.pages.FeedbackPage;
import com.pages.LoginPage;

public class FeeCalculatorPageTest {

    WebDriver driver;
    FeeCalculatorPage calculator;

    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.get("file:///C:/Users/shara/student-portal-testing-project/fee-calculator.html");
        calculator = new FeeCalculatorPage(driver);
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

    @Test
    public void verifyTitle() throws InterruptedException{
        String title = driver.getTitle();
        Assert.assertEquals(title, "Fee Calculator");
        Thread.sleep(3000);
    }

    @Test
    public void verifydiscountPlaceholder() throws InterruptedException{
        String value = calculator.getdiscountPlaceholder();
        Assert.assertEquals(value, "Enter discount percentage");
        Thread.sleep(3000);
    }

    @Test
    public void validateEmptyFields() throws InterruptedException{
        calculator.clickCalculate();
        String value = calculator.getMessage();
        Assert.assertEquals(value, "Course is required");
        Thread.sleep(3000);
    }

    @Test
    public void verifyEmptyDiscount() throws InterruptedException{
        WebElement value = driver.findElement(By.id("course"));
        Select option = new Select(value);
        option.selectByValue("35000");
        calculator.clickCalculate();
        String value1 = calculator.getMessage();
        Assert.assertEquals(value1, "Discount is required");
        Thread.sleep(3000);
    }

    @Test
    public void verifyInvalidDiscount() throws InterruptedException{
        WebElement value = driver.findElement(By.id("course"));
        Select option = new Select(value);
        option.selectByValue("35000");
        calculator.enterDiscountPercentage("abc");
        calculator.clickCalculate();
        String value1 = calculator.getMessage();
        Assert.assertEquals(value1, "Discount should be a number");
        Thread.sleep(3000);
    }

    @Test
    public void verifyInvalidDiscount1() throws InterruptedException{
        WebElement value = driver.findElement(By.id("course"));
        Select option = new Select(value);
        option.selectByValue("35000");
        calculator.enterDiscountPercentage("-5");
        calculator.clickCalculate();
        String value1 = calculator.getMessage();
        Assert.assertEquals(value1, "Discount should be between 0 and 50");
        Thread.sleep(3000);
    }

    @Test
    public void verifyInvalidDiscount2() throws InterruptedException{
        WebElement value = driver.findElement(By.id("course"));
        Select option = new Select(value);
        option.selectByValue("35000");
        calculator.enterDiscountPercentage("60");
        calculator.clickCalculate();
        String value1 = calculator.getMessage();
        Assert.assertEquals(value1, "Discount should be between 0 and 50");
        Thread.sleep(3000);
    }

    @Test
    public void verifyValidDiscount() throws InterruptedException{
        WebElement value = driver.findElement(By.id("course"));
        Select option = new Select(value);
        option.selectByValue("30000");
        calculator.enterDiscountPercentage("10");
        calculator.clickCalculate();
        String value1 = calculator.getMessage1();
        Assert.assertEquals(value1, "Final Fee: Rs.27000");
        Thread.sleep(3000);
    }


    @Test
    public void verifyValidDiscount1() throws InterruptedException{
        WebElement value = driver.findElement(By.id("course"));
        Select option = new Select(value);
        option.selectByValue("25000");
        calculator.enterDiscountPercentage("20");
        calculator.clickCalculate();
        String value1 = calculator.getMessage1();
        Assert.assertEquals(value1, "Final Fee: Rs.20000");
        Thread.sleep(3000);
    }
    
}
