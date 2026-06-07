package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {

    // Locators
    private By completeHeader = By.className("complete-header");
    private By backHomeBtn = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public String getSuccessMessage() {
        return readText(completeHeader);
    }

    public void clickBackHome() {
        click(backHomeBtn);
    }
}
