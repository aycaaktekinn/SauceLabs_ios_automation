package com.saucelabs.ios.steps;

import com.saucelabs.ios.pages.ProductDetailsPage;
import com.saucelabs.ios.pages.ProductsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.saucelabs.ios.pages.ProductDetailsPage;
import org.testng.Assert;

/**
 * Ürünler ekranındaki işlemlerin Cucumber adımlarını içerir.
 */
public class ProductSteps {

    private final ProductsPage productsPage = new ProductsPage();
    private ProductDetailsPage productDetailsPage;
    private static final Logger logger =
            LoggerFactory.getLogger(ProductSteps.class);

    @When("Kullanıcı görünüm butonuna tıklar")
    public void kullaniciGorunumButonunaTiklar() {
        productsPage.clickViewToggleButton();
    }
    @When("Kullanıcı sıralama butonuna tıklar")
    public void kullaniciSiralamaButonunaTiklar() {
        productsPage.clickSortButton();
    }

    @When("Kullanıcı {string} seçeneğini seçer")
    public void kullaniciSiralamaSeceneginiSecer(String option) {

        if ("Price (low to high)".equals(option)) {
            productsPage.selectPriceLowToHigh();
            return;
        }

        throw new IllegalArgumentException(
                "Desteklenmeyen sıralama seçeneği: " + option
        );
    }
    @When("Kullanıcı {string} ürününe tıklar")
    public void kullaniciUrununeTiklar(String productName) {

        logger.info("Ürüne tıklanıyor: {}", productName);

        productsPage.clickProductByName(productName);

        productDetailsPage = new ProductDetailsPage();
    }

    @Then("Ürün detay sayfasında {string} ürününün açıldığı doğrulanır")
    public void urunDetaySayfasindaUrununAcildigiDogrulanir(String expectedProductName) {

        String actualProductName =
                productDetailsPage.getProductName(expectedProductName);

        logger.info(
                "Beklenen ürün: {}, açılan ürün: {}",
                expectedProductName,
                actualProductName
        );

        Assert.assertEquals(
                actualProductName,
                expectedProductName,
                "Yanlış ürün detay sayfası açıldı."
        );
    }

    @Then("Listedeki ilk ürünün {string} olduğu doğrulanır")
    public void listedekiIlkUrununOlduguDogrulanir(String expectedProductName) {

        String actualProductName =
                productsPage.getFirstProductName();

        logger.info(
                "Beklenen ilk ürün: {}, görünen ilk ürün: {}",
                expectedProductName,
                actualProductName
        );

        Assert.assertEquals(
                actualProductName,
                expectedProductName,
                "Ürünler beklenen sıralamada değil."
        );
    }
    @When("Kullanıcı listedeki ilk ürünü seçer")
    public void kullaniciListedekiIlkUrunuSecer() {

        productsPage.selectFirstProduct();

        productDetailsPage = new ProductDetailsPage();
    }
    @When("Kullanıcı ADD TO CART butonuna tıklar")
    public void kullaniciAddToCartButonunaTiklar() {
        productDetailsPage.clickAddToCartButton();
    }

}