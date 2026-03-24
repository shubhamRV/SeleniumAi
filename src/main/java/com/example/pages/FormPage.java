package com.example.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FormPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(id = "name")
    private WebElement nameInput;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "phone")
    private WebElement phoneInput;

    @FindBy(id = "textarea")
    private WebElement addressInput;

    @FindBy(id = "male")
    private WebElement maleRadio;

    @FindBy(id = "country")
    private WebElement countryInput;

    @FindBy(xpath = "//button[text()='Submit']")
    private WebElement submitButton;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    @FindBy(id = "colors")
    private WebElement colorsDropdown;

    @FindBy(xpath = "//button[text()='Simple Alert']")
    private WebElement simpleAlertButton;

    @FindBy(xpath = "//button[text()='Confirmation Alert']")
    private WebElement confirmationAlertButton;

    @FindBy(xpath = "//button[text()='Prompt Alert']")
    private WebElement promptAlertButton;

    @FindBy(id = "PopUp")
    private WebElement popUpButton;

    @FindBy(id = "shadow_host")
    private WebElement shadowHost;

    public FormPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void fillName(String name) {
        wait.until(ExpectedConditions.visibilityOf(nameInput)).clear();
        nameInput.sendKeys(name);
    }

    public void fillEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailInput)).clear();
        emailInput.sendKeys(email);
    }

    public void fillPhone(String phone) {
        wait.until(ExpectedConditions.visibilityOf(phoneInput)).clear();
        phoneInput.sendKeys(phone);
    }

    public void fillAddress(String address) {
        wait.until(ExpectedConditions.visibilityOf(addressInput)).clear();
        addressInput.sendKeys(address);
    }

    public void selectGender(String gender) {
        if (gender.equalsIgnoreCase("male")) {
            wait.until(ExpectedConditions.elementToBeClickable(maleRadio)).click();
        }
        // Add more gender options if needed
    }

    public void selectCountry(String country) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOf(countryInput)));
        select.selectByVisibleText(country);
    }

    public void submitForm() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    public void selectCountryDropdown(String country) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOf(countryInput)));
        select.selectByVisibleText(country);
    }

    public void selectColors(String... colors) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOf(colorsDropdown)));
        for (String color : colors) {
            select.selectByVisibleText(color);
        }
    }

    public void clickSimpleAlert() {
        wait.until(ExpectedConditions.elementToBeClickable(simpleAlertButton)).click();
    }

    public void clickConfirmationAlert() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmationAlertButton)).click();
    }

    public void clickPromptAlert() {
        wait.until(ExpectedConditions.elementToBeClickable(promptAlertButton)).click();
    }

    public void clickPopUp() {
        wait.until(ExpectedConditions.elementToBeClickable(popUpButton)).click();
    }

    public void clickBlogLinkInShadowDom() {
        wait.until(ExpectedConditions.visibilityOf(shadowHost));
        SearchContext shadowRoot = shadowHost.getShadowRoot();
        WebElement blogLink = wait.until(driver ->
            shadowRoot.findElement(By.cssSelector("a[href='https://www.pavantestingtools.com/']"))
        );
        blogLink.click();
    }
}
