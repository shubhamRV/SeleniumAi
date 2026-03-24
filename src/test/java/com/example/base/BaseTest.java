package com.example.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

public abstract class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = WebDriverManager.getDriver();
        driver.manage().window().maximize();     
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        System.out.println("setUp: " + getClass().getSimpleName() +
            " Thread: " + Thread.currentThread().getId() +
            " Driver: " + driver.hashCode());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        System.out.println("tearDown: " + getClass().getSimpleName() +
            " Thread: " + Thread.currentThread().getId());
        WebDriverManager.quitDriver();
    }
}
