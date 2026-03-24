package com.example.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.net.URL;
import java.net.MalformedURLException;

public class WebDriverManager {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private WebDriverManager() {}

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            String hubUrl = System.getProperty("selenium.hub.url");
            if (hubUrl != null) {
                try {
                    driver.set(new RemoteWebDriver(new URL(hubUrl), new org.openqa.selenium.chrome.ChromeOptions()));
                } catch (MalformedURLException e) {
                    throw new RuntimeException("Invalid Selenium Hub URL", e);
                }
            } else {
                driver.set(new ChromeDriver());
            }
        }
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}