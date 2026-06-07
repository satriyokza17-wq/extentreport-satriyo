package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "LOG-001: Login dengan kredensial valid")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(getDriver().getCurrentUrl().contains("/inventory.html"), "Redirect ke halaman Products gagal!");
    }

    @Test(description = "LOG-002: Login dengan password salah")
    public void testWrongPassword() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("standard_user", "wrong");
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Username and password do not match any user in this service"), "Pesan error password salah tidak sesuai: " + error);
    }

    @Test(description = "LOG-003: Login dengan username kosong")
    public void testEmptyUsername() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("", "secret_sauce");
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Username is required"), "Pesan error username kosong tidak sesuai: " + error);
    }

    @Test(description = "LOG-004: Login dengan password kosong")
    public void testEmptyPassword() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("standard_user", "");
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Password is required"), "Pesan error password kosong tidak sesuai: " + error);
    }

    @Test(description = "LOG-005: Login dengan username dan password kosong")
    public void testEmptyUsernameAndPassword() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("", "");
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Username is required"), "Pesan error semua field kosong tidak sesuai: " + error);
    }

    @Test(description = "LOG-006: Login dengan locked out user")
    public void testLockedOutUser() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("locked_out_user", "secret_sauce");
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Sorry, this user has been locked out."), "Pesan error locked user tidak sesuai: " + error);
    }
}
