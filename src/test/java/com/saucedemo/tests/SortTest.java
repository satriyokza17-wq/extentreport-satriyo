package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortTest extends BaseTest {
    private ProductsPage productsPage;

    @BeforeMethod
    public void loginAndGoToProducts() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(getDriver());
    }

    @Test(description = "SORT-001: Sort Nama Produk dari Z ke A")
    public void testSortNameZToA() {
        productsPage.selectSortOption("Name (Z to A)");
        List<String> actualNames = productsPage.getProductNames();
        
        List<String> expectedNames = new ArrayList<>(actualNames);
        Collections.sort(expectedNames, Collections.reverseOrder());
        
        Assert.assertEquals(actualNames, expectedNames, "Urutan nama produk tidak terurut Z-A!");
    }

    @Test(description = "SORT-002: Sort Nama Produk dari A ke Z")
    public void testSortNameAToZ() {
        productsPage.selectSortOption("Name (A to Z)");
        List<String> actualNames = productsPage.getProductNames();
        
        List<String> expectedNames = new ArrayList<>(actualNames);
        Collections.sort(expectedNames);
        
        Assert.assertEquals(actualNames, expectedNames, "Urutan nama produk tidak terurut A-Z!");
    }

    @Test(description = "SORT-003: Sort Harga Produk dari Terendah ke Tertinggi")
    public void testSortPriceLowToHigh() {
        productsPage.selectSortOption("Price (low to high)");
        List<Double> actualPrices = productsPage.getProductPrices();
        
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);
        
        Assert.assertEquals(actualPrices, expectedPrices, "Urutan harga produk tidak terurut Low-High!");
    }

    @Test(description = "SORT-004: Sort Harga Produk dari Tertinggi ke Terendah")
    public void testSortPriceHighToLow() {
        productsPage.selectSortOption("Price (high to low)");
        List<Double> actualPrices = productsPage.getProductPrices();
        
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices, Collections.reverseOrder());
        
        Assert.assertEquals(actualPrices, expectedPrices, "Urutan harga produk tidak terurut High-Low!");
    }

    @Test(description = "SORT-005: Verifikasi urutan salah setelah sort (Negative Validation)")
    public void testVerifyWrongOrderAfterSort() {
        // Sort A-Z
        productsPage.selectSortOption("Name (A to Z)");
        List<String> actualNames = productsPage.getProductNames();
        
        // Buat urutan Z-A sebagai urutan salah (karena kita menyortir A-Z)
        List<String> wrongOrder = new ArrayList<>(actualNames);
        Collections.sort(wrongOrder, Collections.reverseOrder());
        
        // Pastikan urutan aktual A-Z TIDAK SAMA dengan urutan Z-A
        Assert.assertNotEquals(actualNames, wrongOrder, "Urutan aktual A-Z sama dengan Z-A (melanggar aturan sorting)!");
    }
}
