
package com.example;

import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.Set;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.example.util.DatePickerUtil;
import com.example.base.BaseTest;
import com.example.pages.FormPage;


public class SampleSeleniumTest extends BaseTest {

    @Test
    public void testFormFillAndSubmit() throws InterruptedException {
        driver.get("https://testautomationpractice.blogspot.com/");
        FormPage formPage = new FormPage(driver, wait);
        formPage.fillName("Test User");
        formPage.fillEmail("testuser@example.com");
        formPage.fillPhone("1234567890");
        formPage.fillAddress("Test Address");
        formPage.selectGender("male");
        formPage.submitForm();
        formPage.selectCountryDropdown("India");
        formPage.selectColors("Red");
        DatePickerUtil.selectDate(driver, "datepicker", "15", "August", "2024");
        Thread.sleep(10000);
        // Add assertion or wait for a result if needed
    }

    @Test(groups = {"smoke"})
    public void testAlerts() throws InterruptedException {
        driver.get("https://testautomationpractice.blogspot.com/");
        FormPage formPage = new FormPage(driver, wait);
        // Simple Alert
        formPage.clickSimpleAlert();
        wait.until(ExpectedConditions.alertIsPresent());
        String alertText = driver.switchTo().alert().getText();
        Assert.assertEquals(alertText, "I am an alert boxes!", "Alert text should match expected");
        driver.switchTo().alert().accept();
        // Confirmation Alert
        formPage.clickConfirmationAlert();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().dismiss();
        // Prompt Alert
        formPage.clickPromptAlert();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().sendKeys("Prompt Test");
        driver.switchTo().alert().accept();
        Thread.sleep(5000);
    }

    @Test(groups = {"smoke"})
    public void testNewWindowAndTab() throws InterruptedException {
        driver.get("https://testautomationpractice.blogspot.com/");
        Set<String> windowsSet = driver.getWindowHandles();
        FormPage formPage = new FormPage(driver, wait);
        formPage.clickPopUp();
        for (String handle : driver.getWindowHandles()) {
            if (!windowsSet.contains(handle)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        System.out.println("New Window Title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("Seleniums"), "New window title should contain 'Selenium'");
    }
}
