package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    // Locators
    private By cartItem = By.className("cart_item");
    private By itemName = By.className("inventory_item_name");
    private By checkoutBtn = By.id("checkout");
    private By continueShoppingBtn = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getCartItemNames() {
        List<WebElement> items = driver.findElements(itemName);
        List<String> names = new ArrayList<>();
        for (WebElement item : items) {
            names.add(item.getText());
        }
        return names;
    }

    private WebElement getCartItemContainer(String name) {
        List<WebElement> items = driver.findElements(cartItem);
        for (WebElement item : items) {
            WebElement nameEl = item.findElement(itemName);
            if (nameEl.getText().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    public void removeProduct(String name) {
        WebElement container = getCartItemContainer(name);
        if (container != null) {
            WebElement removeBtn = container.findElement(By.tagName("button"));
            click(removeBtn);
        } else {
            throw new RuntimeException("Product not found in cart: " + name);
        }
    }

    public void clickCheckout() {
        click(checkoutBtn);
    }

    public void clickContinueShopping() {
        click(continueShoppingBtn);
    }
}
