package com.example.util;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DatePickerUtil {
    private static int getMonthIndex(String month) {
        String[] months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        for (int i = 0; i < months.length; i++) {
            if (months[i].equalsIgnoreCase(month)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Invalid month: " + month);
    }

    public static void selectDate(WebDriver driver, String datepickerId, String day, String month, String year) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Open the datepicker
        WebElement dateInput = wait.until(ExpectedConditions.elementToBeClickable(By.id(datepickerId)));
        dateInput.click();

        // Wait for the datepicker to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("ui-datepicker-calendar")));

        // Loop until the correct month and year are displayed
        while (true) {
            String displayedMonth = driver.findElement(By.className("ui-datepicker-month")).getText();
            String displayedYear = driver.findElement(By.className("ui-datepicker-year")).getText();
            if (displayedMonth.equalsIgnoreCase(month) && displayedYear.equals(year)) {
                break;
            }
            int displayedMonthIdx = getMonthIndex(displayedMonth);
            int targetMonthIdx = getMonthIndex(month);
            int displayedYearInt = Integer.parseInt(displayedYear);
            int targetYearInt = Integer.parseInt(year);
            if (displayedYearInt > targetYearInt || (displayedYearInt == targetYearInt && displayedMonthIdx > targetMonthIdx)) {
                // Go to previous month
                driver.findElement(By.className("ui-datepicker-prev")).click();
            } else {
                // Go to next month
                driver.findElement(By.className("ui-datepicker-next")).click();
            }
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("ui-datepicker-calendar")));
        }

        // Select the day
        WebElement dayElement = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//table[contains(@class,'ui-datepicker-calendar')]//a[text()='" + day + "']")));
        dayElement.click();
    }
}
