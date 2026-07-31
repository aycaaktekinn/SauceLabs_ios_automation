package com.saucelabs.ios.pages;

import com.saucelabs.ios.base.BasePage;
import com.saucelabs.ios.utils.LocatorReader;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * Ürün detay sayfasındaki işlemleri yönetir.
 */
public class ProductDetailsPage extends BasePage {

    private static final String PAGE_NAME = "productDetailsPage";

    private final By addToCartButton =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "addToCartButton"
            );

    /**
     * Ürün detay sayfasında beklenen ürün adını bulur.
     */
    public String getProductName(String expectedProductName) {

        By productNameLocator =
                AppiumBy.iOSNsPredicateString(
                        "label == '" + expectedProductName + "'"
                );

        return getText(productNameLocator);
    }

    /**
     * ADD TO CART butonu ilk anda görünür değilse
     * ekranı aşağı kaydırıp tekrar tıklamayı dener.
     */
    public void clickAddToCartButton() {

        try {
            click(addToCartButton);
        } catch (Exception firstClickException) {

            scrollDown();

            click(addToCartButton);
        }
    }
}