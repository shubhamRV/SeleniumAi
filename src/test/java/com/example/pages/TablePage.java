package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class TablePage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//input[@type='file']")
    private WebElement fileInput;

    @FindBy(id = "draggable")
    private WebElement draggable;

    @FindBy(id = "droppable")
    private WebElement droppable;

    @FindBy(id = "start-date")
    private WebElement startDateInput;

    @FindBy(id = "end-date")
    private WebElement endDateInput;

    @FindBy(className = "submit-btn")
    private WebElement submitBtn;

    @FindBy(xpath = "//table[@name='BookTable']/tbody/tr")
    private List<WebElement> bookTableRows;

    @FindBy(xpath = "//table[@id='taskTable']/tbody/tr")
    private List<WebElement> taskTableRows;

    @FindBy(xpath = "//table[@id='taskTable']/thead/tr/th")
    private List<WebElement> taskTableHeaders;

    @FindBy(tagName = "a")
    private List<WebElement> links;

    public TablePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get("https://testautomationpractice.blogspot.com/");
    }

    public void uploadFile(String filePath) throws InterruptedException {
        wait.until(ExpectedConditions.visibilityOf(fileInput)).sendKeys(filePath);
        Thread.sleep(1000);
    }

    public void dragAndDrop() {
        wait.until(ExpectedConditions.visibilityOf(draggable));
        wait.until(ExpectedConditions.visibilityOf(droppable));
        Actions actions = new Actions(driver);
        actions.dragAndDrop(draggable, droppable).perform();
    }

    public boolean isDropped() {
        wait.until(ExpectedConditions.visibilityOf(droppable));
        return droppable.getText().toLowerCase().contains("dropped");
    }

    public void selectDateRange(String start, String end) throws InterruptedException {
        wait.until(ExpectedConditions.visibilityOf(startDateInput)).sendKeys(start);
        wait.until(ExpectedConditions.visibilityOf(endDateInput)).sendKeys(end);
        wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
        Thread.sleep(1000);
    }

    public int countSeleniumBooks() {
        int count = 0;
        for (int i = 1; i < bookTableRows.size(); i++) {
            WebElement subjectCell = bookTableRows.get(i).findElements(By.tagName("td")).get(2);
            if (subjectCell.getText().equals("Selenium")) {
                count++;
            }
        }
        return count;
    }

    public int checkDynamicTableSpeeds() {
        int networkColIndex = -1;
        for (int j = 0; j < taskTableHeaders.size(); j++) {
            if (taskTableHeaders.get(j).getText().contains("Network")) {
                networkColIndex = j;
                break;
            }
        }
        int validSpeeds = 0;
        for (WebElement row : taskTableRows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (networkColIndex >= 0 && cells.size() > networkColIndex) {
                String speed = cells.get(networkColIndex).getText();
                int speedValue = Integer.parseInt(speed.replace(" MB/s", ""));
                if (speedValue > 10) validSpeeds++;
            }
        }
        return validSpeeds;
    }

    public int countBrokenLinks() throws Exception {
        int brokenCount = 0;
        for (WebElement link : links) {
            String url = link.getAttribute("href");
            if (url == null || url.isEmpty() || url.startsWith("javascript")) {
                continue;
            }
            try {
                HttpURLConnection connection = (HttpURLConnection) (new URL(url).openConnection());
                connection.setRequestMethod("HEAD");
                connection.connect();
                int respCode = connection.getResponseCode();
                if (respCode >= 400) {
                    brokenCount++;
                }
            } catch (Exception e) {
                brokenCount++;
            }
        }
        return brokenCount;
    }
}
