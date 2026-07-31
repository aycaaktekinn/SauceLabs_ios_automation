package com.saucelabs.ios.steps;

import com.saucelabs.ios.pages.LoginPage;
import com.saucelabs.ios.pages.ProductsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginSteps {

    private LoginPage loginPage;
    private ProductsPage productsPage;
    private static final Logger logger =
            LoggerFactory.getLogger(LoginSteps.class);

    @Given("Swag Labs iOS uygulaması açılır")
    public void swagLabsIosUygulamasiAcilir() {

        logger.info("Swag Labs iOS uygulaması açıldı.");

        loginPage = new LoginPage();
    }

    @When("Kullanıcı kullanıcı adı alanına {string} yazar")
    public void kullaniciKullaniciAdiAlaninaYazar(String username) {

        logger.info("Kullanıcı adı alanı dolduruluyor. Kullanıcı: {}", username);

        loginPage.enterUsername(username);
    }

    @When("Kullanıcı şifre alanına {string} yazar")
    public void kullaniciSifreAlaninaYazar(String password) {

        /*
         * Güvenlik nedeniyle şifrenin kendisini loglamıyoruz.
         */
        logger.info("Şifre alanı dolduruluyor.");

        loginPage.enterPassword(password);
    }

    @When("Kullanıcı LOGIN butonuna tıklar")
    public void kullaniciLoginButonunaTiklar() {

        logger.info("LOGIN butonuna tıklanıyor.");

        loginPage.clickLoginButton();
    }
    @Then("Hatalı giriş uyarı mesajının görüntülendiği doğrulanır")
    public void hataliGirisUyariMesajininGoruntulendigiDogrulanir() {

        boolean isDisplayed =
                loginPage.isLoginErrorMessageDisplayed();

        logger.info(
                "Hatalı giriş uyarı mesajı görünürlük sonucu: {}",
                isDisplayed
        );

        Assert.assertTrue(
                isDisplayed,
                "Hatalı giriş sonrasında uyarı mesajı görüntülenmedi."
        );
    }

    @Then("PRODUCTS sayfasının açıldığı doğrulanır")
    public void productsSayfasininAcildigiDogrulanir() {

        productsPage = new ProductsPage();

        boolean isDisplayed = productsPage.isProductsPageDisplayed();

        logger.info(
                "PRODUCTS sayfası görünürlük sonucu: {}",
                isDisplayed
        );

        Assert.assertTrue(
                isDisplayed,
                "PRODUCTS sayfası açılmadı."
        );
    }
}