package com.anand;

import com.aventstack.extentreports.ExtentReports;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import resources.ExtentReporterNG;

public class BaseTest {

    public WebDriver driver;
    public static ExtentReports extent;

    @BeforeSuite
    public void setupReport() {

        extent = ExtentReporterNG.GenrateReport();
    }

    @BeforeMethod
    public void initializeDriver() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(
                "https://rahulshettyacademy.com/AutomationPractice/"
        );
    }
    @AfterMethod
    public void tearDown() {

        if(driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void flushReport() {

        extent.flush();
    }
}