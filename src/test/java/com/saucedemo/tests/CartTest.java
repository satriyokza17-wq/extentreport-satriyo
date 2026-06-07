package com.saucedemo.tests;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
    private ProductsPage productsPage;

    @BeforeMethod
    public void loginAndGoToProducts() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(getDriver());
    }

    @Test(description = "CART-001: Tambah 1 produk ke keranjang")
    public void testAddOneProduct() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.waitForCartBadgeCount(1);
        Assert.assertEquals(productsPage.getCartBadgeCount(), 1, "Jumlah badge keranjang tidak sesuai!");
    }

    @Test(description = "CART-002: Tambah 2 produk ke keranjang")
    public void testAddTwoProducts() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.addProductToCart("Sauce Labs Bolt T-Shirt");
        productsPage.waitForCartBadgeCount(2);
        Assert.assertEquals(productsPage.getCartBadgeCount(), 2, "Jumlah badge keranjang tidak sesuai!");
    }

    @Test(description = "CART-003: Hapus produk dari keranjang")
    public void testRemoveProductFromCart() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.waitForCartBadgeCount(1);
        
        productsPage.removeProductFromCart("Sauce Labs Backpack");
        productsPage.waitForCartBadgeCount(0);
        Assert.assertEquals(productsPage.getCartBadgeCount(), 0, "Produk tidak berhasil dihapus (badge masih ada)!");
        
        // Cek juga di Cart Page
        productsPage.clickCartIcon();
        waitForUrlToContain("/cart.html");
        
        CartPage cartPage = new CartPage(getDriver());
        Assert.assertTrue(cartPage.getCartItemNames().isEmpty(), "Keranjang harusnya kosong!");
    }

    @Test(description = "CART-004: Navigasi ke halaman keranjang belanja")
    public void testNavigateToCart() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.clickCartIcon();
        waitForUrlToContain("/cart.html");
        
        Assert.assertTrue(getDriver().getCurrentUrl().contains("/cart.html"), "Navigasi ke halaman cart gagal!");
        CartPage cartPage = new CartPage(getDriver());
        Assert.assertTrue(cartPage.getCartItemNames().contains("Sauce Labs Backpack"), "Produk tidak ditemukan di keranjang!");
    }
}
