package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.ArrayList;
import java.util.List;

public class CheckoutStepTwoPage extends BasePage {

    // Locators
    private By itemName = By.className("inventory_item_name");
    private By subtotalLabel = By.className("summary_subtotal_label");
    private By taxLabel = By.className("summary_tax_label");
    private By totalLabel = By.className("summary_total_label");
    private By finishBtn = By.id("finish");
    private By cancelBtn = By.id("cancel");

    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getProductNames() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(itemName));
        List<WebElement> elements = driver.findElements(itemName);
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {
            names.add(el.getText());
        }
        return names;
    }

    public double getItemTotal() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(subtotalLabel));
        String text = el.getText().replace("Item total: $", "").trim();
        return Double.parseDouble(text);
    }

    public double getTax() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(taxLabel));
        String text = el.getText().replace("Tax: $", "").trim();
        return Double.parseDouble(text);
    }

    public double getTotal() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(totalLabel));
        String text = el.getText().replace("Total: $", "").trim();
        return Double.parseDouble(text);
    }

    public void clickFinish() {
        click(finishBtn);
    }

    public void clickCancel() {
        click(cancelBtn);
    }
}
