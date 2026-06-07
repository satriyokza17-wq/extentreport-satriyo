package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutStepOnePage extends BasePage {

    // Locators
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueBtn = By.id("continue");
    private By cancelBtn = By.id("cancel");
    private By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
    }

    public void fillInformation(String first, String last, String postal) {
        writeText(firstNameField, first);
        writeText(lastNameField, last);
        writeText(postalCodeField, postal);
    }

    public void clickContinue() {
        click(continueBtn);
    }

    public void clickCancel() {
        click(cancelBtn);
    }

    public String getErrorMessage() {
        try {
            return readText(errorMessage);
        } catch (Exception e) {
            return "";
        }
    }
}
