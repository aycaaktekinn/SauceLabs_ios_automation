package com.saucelabs.ios.pages;

import com.saucelabs.ios.base.BasePage;
import com.saucelabs.ios.utils.LocatorReader;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * PRODUCTS ekranındaki ürün, görünüm ve sıralama işlemlerini yönetir.
 */
public class ProductsPage extends BasePage {

    private static final String PAGE_NAME = "productsPage";

    private final By productsTitle =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "productsTitle"
            );

    private final By viewToggleButton =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "viewToggleButton"
            );

    private final By sortButton =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "sortButton"
            );

    private final By priceLowToHighOption =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "priceLowToHighOption"
            );

    private final By productCards =
            LocatorReader.getLocator(
                    PAGE_NAME,
                    "productCards"
            );

    /**
     * PRODUCTS sayfasının açılıp açılmadığını kontrol eder.
     *
     * @return PRODUCTS başlığı görünüyorsa true
     */
    public boolean isProductsPageDisplayed() {
        return isDisplayed(productsTitle);
    }

    /**
     * Ürün listesinin görünüm biçimini değiştirir.
     */
    public void clickViewToggleButton() {
        click(viewToggleButton);
    }

    /**
     * Ürün sıralama seçeneklerini açar.
     */
    public void clickSortButton() {
        click(sortButton);
    }

    /**
     * Ürünleri düşük fiyattan yüksek fiyata sıralar.
     */
    public void selectPriceLowToHigh() {
        click(priceLowToHighOption);
    }

    /**
     * Ürün listesindeki ilk ürün kartına tıklar.
     *
     * Bu metot E2E senaryosunda kullanılır.
     */
    public void selectFirstProduct() {

        List<WebElement> products =
                findElements(productCards);

        if (products.isEmpty()) {
            throw new IllegalStateException(
                    "Ürün listesinde seçilebilecek ürün bulunamadı."
            );
        }

        products.get(0).click();
    }

    /**
     * Parametre olarak verilen ürün adına tıklar.
     *
     * Örnek:
     * Sauce Labs Backpack
     *
     * @param productName tıklanacak ürünün adı
     */
    public void clickProductByName(String productName) {

        By productLocator =
                AppiumBy.iOSNsPredicateString(
                        "label == '" + productName + "'"
                );

        click(productLocator);
    }

    /**
     * Ürün listesindeki ilk ürünün adını döndürür.
     *
     * Ürün kartının label bilgisi ürün adı, fiyat ve buton
     * metnini birlikte içerdiği için bilinen ürün adlarını
     * label içerisinden kontrol ediyoruz.
     *
     * @return ilk ürünün adı
     */
    public String getFirstProductName() {

        List<WebElement> products =
                findElements(productCards);

        if (products.isEmpty()) {
            throw new IllegalStateException(
                    "Ürün listesinde ürün bulunamadı."
            );
        }

        String label =
                products.get(0).getAttribute("label");

        if (label == null || label.isBlank()) {
            throw new IllegalStateException(
                    "İlk ürünün label bilgisi alınamadı."
            );
        }

        if (label.contains("Sauce Labs Onesie")) {
            return "Sauce Labs Onesie";
        }

        if (label.contains("Sauce Labs Bike Light")) {
            return "Sauce Labs Bike Light";
        }

        if (label.contains("Sauce Labs Bolt T-Shirt")) {
            return "Sauce Labs Bolt T-Shirt";
        }

        if (label.contains("Test.allTheThings() T-Shirt (Red)")) {
            return "Test.allTheThings() T-Shirt (Red)";
        }

        if (label.contains("Sauce Labs Backpack")) {
            return "Sauce Labs Backpack";
        }

        if (label.contains("Sauce Labs Fleece Jacket")) {
            return "Sauce Labs Fleece Jacket";
        }

        /*
         * Bilinen ürünlerden biri değilse label değerini döndürür.
         * Böylece hata ayıklarken gerçek değer görülebilir.
         */
        return label;
    }
}