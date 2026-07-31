package com.saucelabs.ios.steps;

import com.saucelabs.ios.pages.CartPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;

/**
 * Sepet işlemlerinin Cucumber adımlarını içerir.
 */
public class CartSteps {

    private final CartPage cartPage = new CartPage();
    private static final Logger logger =
            LoggerFactory.getLogger(CartSteps.class);

    @When("Kullanıcı sepet ikonuna tıklar")
    public void kullaniciSepetIkonunaTiklar() {

        logger.info("Sepet ikonuna tıklanıyor.");

        cartPage.clickCartIcon();
    }

    @Then("Sepet sayfasının açıldığı doğrulanır")
    public void sepetSayfasininAcildigiDogrulanir() {

        boolean isDisplayed = cartPage.isCartPageDisplayed();

        logger.info(
                "Sepet sayfası görünürlük sonucu: {}",
                isDisplayed
        );

        Assert.assertTrue(
                isDisplayed,
                "Sepet ikonuna tıklanmasına rağmen YOUR CART sayfası açılmadı."
        );
    }

    @Then("Seçilen ürünün sepette bulunduğu doğrulanır")
    public void secilenUrununSepetteBulunduguDogrulanir() {

        boolean isProductDisplayed =
                cartPage.isSelectedProductDisplayed();

        logger.info(
                "Seçilen ürünün sepette bulunma sonucu: {}",
                isProductDisplayed
        );

        Assert.assertTrue(
                isProductDisplayed,
                "Seçilen ürün sepette bulunamadı."
        );
    }
}
