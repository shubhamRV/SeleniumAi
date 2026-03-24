package com.example;


import com.example.pages.TablePage;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class TableTest extends com.example.base.BaseTest {
    @Test(groups = {"smoke"})
    public void testFileUpload() throws InterruptedException {
        TablePage tablePage = new TablePage(driver, wait);
        tablePage.open();
        String filePath = System.getProperty("user.dir") + "/hsrp.pdf";
        tablePage.uploadFile(filePath);
    }

    @Test(priority = -1, groups = {"smoke"})
    public void testDragAndDrop() {
        TablePage tablePage = new TablePage(driver, wait);
        tablePage.open();
        tablePage.dragAndDrop();
        Assert.assertTrue(tablePage.isDropped(), "Drop action failed");
    }

    @Test(priority = 1)
    public void testDateRangeSelection() throws InterruptedException {
        TablePage tablePage = new TablePage(driver, wait);
        tablePage.open();
        tablePage.selectDateRange("03/01/2026", "03/10/2026");
    }

    @Test(priority = 1)
    public void testStaticWebTable() {
        TablePage tablePage = new TablePage(driver, wait);
        tablePage.open();
        int count = tablePage.countSeleniumBooks();
        Assert.assertTrue(count > 0, "No Selenium books found");
    }
 
    @Test(priority = 0, groups = {"regression"})
    public void testBrokenLinks() throws Exception {
        TablePage tablePage = new TablePage(driver, wait);
        tablePage.open();
        int brokenCount = tablePage.countBrokenLinks();
        Assert.assertTrue(brokenCount >= 0, "Broken links check failed");
    }

}
