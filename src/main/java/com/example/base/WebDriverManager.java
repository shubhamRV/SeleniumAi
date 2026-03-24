package com.example.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverManager {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private WebDriverManager() {}

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            // Set up ChromeDriver (assuming chromedriver is in PATH or set via system property)
            System.setProperty("webdriver.chrome.driver", "path/to/chromedriver"); // Update path as needed
            driver.set(new ChromeDriver());
        }
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            System.out.println("Quitting driver for Thread: " + Thread.currentThread().getId());
            driver.get().quit();
            driver.remove();
        }
    }
}