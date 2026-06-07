package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends BasePage {

    // Locators
    private By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private By productItem = By.className("inventory_item");
    private By productName = By.className("inventory_item_name");
    private By productPrice = By.className("inventory_item_price");
    private By cartIcon = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void selectSortOption(String optionText) {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        Select select = new Select(dropdown);
        select.selectByVisibleText(optionText);
    }

    public List<String> getProductNames() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productName));
        List<WebElement> elements = driver.findElements(productName);
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {
            names.add(el.getText());
        }
        return names;
    }

    public List<Double> getProductPrices() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice));
        List<WebElement> elements = driver.findElements(productPrice);
        List<Double> prices = new ArrayList<>();
        for (WebElement el : elements) {
            String priceText = el.getText().replace("$", "").trim();
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }

    private WebElement getProductContainer(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productItem));
        List<WebElement> items = driver.findElements(productItem);
        for (WebElement item : items) {
            WebElement nameEl = item.findElement(productName);
            if (nameEl.getText().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    public void addProductToCart(String name) {
        WebElement container = getProductContainer(name);
        if (container != null) {
            WebElement btn = container.findElement(By.tagName("button"));
            if (btn.getText().equalsIgnoreCase("Add to cart")) {
                click(btn);
            }
        } else {
            throw new RuntimeException("Product not found: " + name);
        }
    }

    public void removeProductFromCart(String name) {
        WebElement container = getProductContainer(name);
        if (container != null) {
            WebElement btn = container.findElement(By.tagName("button"));
            if (btn.getText().equalsIgnoreCase("Remove")) {
                click(btn);
            }
        } else {
            throw new RuntimeException("Product not found: " + name);
        }
    }

    public int getCartBadgeCount() {
        try {
            List<WebElement> badges = driver.findElements(cartBadge);
            if (badges.isEmpty() || !badges.get(0).isDisplayed()) {
                return 0;
            }
            return Integer.parseInt(badges.get(0).getText().trim());
        } catch (Exception e) {
            return 0;
        }
    }

    public void waitForCartBadgeCount(int expectedCount) {
        wait.until(d -> getCartBadgeCount() == expectedCount);
    }

    public void clickCartIcon() {
        click(cartIcon);
    }
}
