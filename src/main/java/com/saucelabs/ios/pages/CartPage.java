package com.saucelabs.ios.pages;

import com.saucelabs.ios.base.BasePage;
import com.saucelabs.ios.driver.DriverManager;
import com.saucelabs.ios.utils.LocatorReader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.HashMap;
import java.util.Map;

/**
 * Sepet ekranındaki işlemleri yönetir.
 */
public class CartPage extends BasePage {

    private static final String PAGE_NAME = "cartPage";

    private final By cartIcon =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "cartIcon"
            );
    private final By cartPageTitle =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "cartPageTitle"
            );
    private final By selectedProductName =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "selectedProductName"
            );

    /**
     * Sepet ikonunun tam merkezine değil,
     * biraz daha aşağısına koordinatla dokunur.
     *
     * Uygulamanın tıklama alanı ile ikonun görünen konumu
     * tam olarak örtüşmediği için bu yöntem kullanılır.
     */
    public void clickCartIcon() {

        WebElement cartElement =
                DriverManager.getDriver().findElement(cartIcon);

        int elementWidth = cartElement.getSize().getWidth();
        int elementHeight = cartElement.getSize().getHeight();

        /*
         * X değeri elementin yatay merkezidir.
         * Y değeri elementin alt kısmına yakın bir noktadır.
         */
        int relativeX = elementWidth / 2;
        int relativeY = Math.max(elementHeight - 2, 1);

        Map<String, Object> tapParameters = new HashMap<>();

        tapParameters.put(
                "elementId",
                ((RemoteWebElement) cartElement).getId()
        );

        tapParameters.put("x", relativeX);
        tapParameters.put("y", relativeY);

        ((JavascriptExecutor) DriverManager.getDriver())
                .executeScript("mobile: tap", tapParameters);
    }
    /**
     * Sepet sayfasının açılıp açılmadığını kontrol eder.
     *
     * @return YOUR CART başlığı görünüyorsa true
     */
    public boolean isCartPageDisplayed() {
        return isDisplayed(cartPageTitle);
    }
    /**
     * Seçilen ürünün sepette görünüp görünmediğini kontrol eder.
     *
     * @return Sauce Labs Onesie ürünü sepette görünüyorsa true
     */
    public boolean isSelectedProductDisplayed() {
        return isDisplayed(selectedProductName);
    }
}