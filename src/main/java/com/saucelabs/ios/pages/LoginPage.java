package com.saucelabs.ios.pages;

import com.saucelabs.ios.base.BasePage;
import com.saucelabs.ios.utils.LocatorReader;
import org.openqa.selenium.By;

/**
 * Swag Labs giriş ekranını temsil eden Page Object sınıfıdır.
 *
 * Locator değerleri bu sınıfın içine yazılmaz.
 * ios-locators.json dosyasından okunur.
 */
public class LoginPage extends BasePage {

    /**
     * JSON içerisindeki sayfa anahtarı.
     *
     * Bu değer ios-locators.json içindeki "loginPage"
     * nesnesiyle aynı olmalıdır.
     */
    private static final String PAGE_NAME = "loginPage";

    private final By usernameInput =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "usernameInput"
            );

    private final By passwordInput =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "passwordInput"
            );

    private final By loginButton =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "loginButton"
            );

    private final By productsTitle =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "productsTitle"
            );
    private final By loginErrorMessage =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "loginErrorMessage"
            );

    /**
     * Kullanıcı adı alanına değer yazar.
     */
    public LoginPage enterUsername(String username) {
        type(usernameInput, username);
        return this;
    }

    /**
     * Şifre alanına değer yazar.
     */
    public LoginPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    /**
     * LOGIN butonuna tıklar.
     */
    public LoginPage clickLoginButton() {
        click(loginButton);
        return this;
    }
    public boolean isLoginErrorMessageDisplayed() {
        return isDisplayed(loginErrorMessage);
    }
    /**
     * Kullanıcı adı ve şifre ile giriş işlemini gerçekleştirir.
     */
    public ProductsPage login(
            String username,
            String password
    ) {

        enterUsername(username);
        enterPassword(password);
        clickLoginButton();

        return new ProductsPage();
    }

    /**
     * Başarılı girişten sonra ürünler ekranının açılıp
     * açılmadığını kontrol eder.
     */
    public boolean isProductsPageDisplayed() {
        return isDisplayed(productsTitle);
    }
}