package com.saucedemo.tests;

import com.saucedemo.pages.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.List;

public class CheckoutTest extends BaseTest {
    private ProductsPage productsPage;

    @BeforeMethod
    public void loginAndGoToProducts() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(getDriver());
    }

    @Test(description = "CHK-001: Checkout sukses dengan 2 produk")
    public void testCompleteCheckout() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.addProductToCart("Sauce Labs Bolt T-Shirt");
        productsPage.clickCartIcon();
        waitForUrlToContain("/cart.html");

        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();
        waitForUrlToContain("/checkout-step-one.html");

        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(getDriver());
        stepOne.fillInformation("John", "Doe", "12345");
        stepOne.clickContinue();
        waitForUrlToContain("/checkout-step-two.html");

        CheckoutStepTwoPage stepTwo = new CheckoutStepTwoPage(getDriver());
        stepTwo.clickFinish();
        waitForUrlToContain("/checkout-complete.html");

        CheckoutCompletePage complete = new CheckoutCompletePage(getDriver());
        String successMsg = complete.getSuccessMessage();
        Assert.assertTrue(successMsg.contains("Thank you for your order"), "Pesan sukses checkout tidak sesuai: " + successMsg);
    }

    @Test(description = "CHK-002: Checkout dengan First Name kosong")
    public void testBlankFirstName() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.clickCartIcon();
        waitForUrlToContain("/cart.html");

        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();
        waitForUrlToContain("/checkout-step-one.html");

        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(getDriver());
        stepOne.fillInformation("", "Doe", "12345");
        stepOne.clickContinue();

        String errorMsg = stepOne.getErrorMessage();
        Assert.assertTrue(errorMsg.contains("First Name is required"), "Error First Name kosong tidak sesuai: " + errorMsg);
    }

    @Test(description = "CHK-003: Checkout dengan Last Name kosong")
    public void testBlankLastName() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.clickCartIcon();
        waitForUrlToContain("/cart.html");

        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();
        waitForUrlToContain("/checkout-step-one.html");

        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(getDriver());
        stepOne.fillInformation("John", "", "12345");
        stepOne.clickContinue();

        String errorMsg = stepOne.getErrorMessage();
        Assert.assertTrue(errorMsg.contains("Last Name is required"), "Error Last Name kosong tidak sesuai: " + errorMsg);
    }

    @Test(description = "CHK-004: Checkout dengan Postal Code kosong")
    public void testBlankPostalCode() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.clickCartIcon();
        waitForUrlToContain("/cart.html");

        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();
        waitForUrlToContain("/checkout-step-one.html");

        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(getDriver());
        stepOne.fillInformation("John", "Doe", "");
        stepOne.clickContinue();

        String errorMsg = stepOne.getErrorMessage();
        Assert.assertTrue(errorMsg.contains("Postal Code is required"), "Error Postal Code kosong tidak sesuai: " + errorMsg);
    }

    @Test(description = "CHK-005: Checkout dengan semua data kosong")
    public void testAllFieldsBlank() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.clickCartIcon();
        waitForUrlToContain("/cart.html");

        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();
        waitForUrlToContain("/checkout-step-one.html");

        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(getDriver());
        stepOne.fillInformation("", "", "");
        stepOne.clickContinue();

        String errorMsg = stepOne.getErrorMessage();
        Assert.assertTrue(errorMsg.contains("First Name is required"), "Error data kosong tidak sesuai: " + errorMsg);
    }

    @Test(description = "CHK-006: Cancel proses checkout data diri")
    public void testCancelCheckoutInfo() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.clickCartIcon();
        waitForUrlToContain("/cart.html");

        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();
        waitForUrlToContain("/checkout-step-one.html");

        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(getDriver());
        stepOne.clickCancel();
        waitForUrlToContain("/cart.html");

        Assert.assertTrue(getDriver().getCurrentUrl().contains("/cart.html"), "Kembali ke halaman cart setelah cancel gagal!");
    }

    @Test(description = "CHK-007: Validasi produk di halaman overview checkout")
    public void testCheckoutOverviewValidation() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.addProductToCart("Sauce Labs Bolt T-Shirt");
        productsPage.clickCartIcon();
        waitForUrlToContain("/cart.html");

        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();
        waitForUrlToContain("/checkout-step-one.html");

        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(getDriver());
        stepOne.fillInformation("John", "Doe", "12345");
        stepOne.clickContinue();
        waitForUrlToContain("/checkout-step-two.html");

        CheckoutStepTwoPage stepTwo = new CheckoutStepTwoPage(getDriver());
        List<String> overviewProducts = stepTwo.getProductNames();

        Assert.assertTrue(overviewProducts.contains("Sauce Labs Backpack"), "Backpack tidak ada di overview!");
        Assert.assertTrue(overviewProducts.contains("Sauce Labs Bolt T-Shirt"), "Bolt T-Shirt tidak ada di overview!");
    }

    @Test(description = "CHK-008: Validasi kalkulasi total harga")
    public void testValidateTotalPrice() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.addProductToCart("Sauce Labs Bolt T-Shirt");
        productsPage.clickCartIcon();
        waitForUrlToContain("/cart.html");

        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();
        waitForUrlToContain("/checkout-step-one.html");

        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(getDriver());
        stepOne.fillInformation("John", "Doe", "12345");
        stepOne.clickContinue();
        waitForUrlToContain("/checkout-step-two.html");

        CheckoutStepTwoPage stepTwo = new CheckoutStepTwoPage(getDriver());
        double itemTotal = stepTwo.getItemTotal();
        double tax = stepTwo.getTax();
        double total = stepTwo.getTotal();

        double expectedSubtotal = 29.99 + 15.99;
        double expectedTotal = expectedSubtotal + tax;

        Assert.assertEquals(itemTotal, expectedSubtotal, 0.01, "Subtotal item tidak sesuai!");
        Assert.assertEquals(total, expectedTotal, 0.01, "Total keseluruhan tidak sesuai!");
    }

    @Test(description = "CHK-009: Klik Finish untuk menyelesaikan pesanan")
    public void testFinishOrder() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.clickCartIcon();
        waitForUrlToContain("/cart.html");

        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();
        waitForUrlToContain("/checkout-step-one.html");

        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(getDriver());
        stepOne.fillInformation("John", "Doe", "12345");
        stepOne.clickContinue();
        waitForUrlToContain("/checkout-step-two.html");

        CheckoutStepTwoPage stepTwo = new CheckoutStepTwoPage(getDriver());
        stepTwo.clickFinish();
        waitForUrlToContain("/checkout-complete.html");

        Assert.assertTrue(getDriver().getCurrentUrl().contains("/checkout-complete.html"), "Redirect ke halaman sukses checkout gagal!");
    }

    @Test(description = "CHK-010: Kembali ke Home setelah selesai pesanan")
    public void testBackHomeAfterOrder() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.clickCartIcon();
        waitForUrlToContain("/cart.html");

        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();
        waitForUrlToContain("/checkout-step-one.html");

        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(getDriver());
        stepOne.fillInformation("John", "Doe", "12345");
        stepOne.clickContinue();
        waitForUrlToContain("/checkout-step-two.html");

        CheckoutStepTwoPage stepTwo = new CheckoutStepTwoPage(getDriver());
        stepTwo.clickFinish();
        waitForUrlToContain("/checkout-complete.html");

        CheckoutCompletePage complete = new CheckoutCompletePage(getDriver());
        complete.clickBackHome();
        waitForUrlToContain("/inventory.html");

        Assert.assertTrue(getDriver().getCurrentUrl().contains("/inventory.html"), "Kembali ke katalog produk setelah Back Home gagal!");
    }
}
