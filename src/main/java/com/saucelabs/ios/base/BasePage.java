package com.saucelabs.ios.base;

import com.saucelabs.ios.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.JavascriptExecutor;

import java.util.HashMap;
import java.util.Map;

/**
 * Bütün Page Object sınıflarında kullanılacak ortak işlemleri içerir.
 *
 * Tıklama, metin yazma ve element bekleme gibi işlemleri her sayfada
 * tekrar tekrar yazmak yerine burada merkezi olarak yönetiyoruz.
 */
public abstract class BasePage {

    /**
     * Elementlerin ekranda görünmesini beklemek için kullanılır.
     */
    private final WebDriverWait wait;

    /**
     * BasePage oluşturulduğunda 15 saniyelik explicit wait hazırlanır.
     */
    protected BasePage() {
        this.wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(15)
        );
    }

    /**
     * Element görünür olana kadar bekler ve elementi döndürür.
     *
     * @param locator aranacak elementin locator bilgisi
     * @return bulunan WebElement
     */
    protected WebElement waitForVisibility(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    /**
     * Element tıklanabilir olana kadar bekleyip tıklar.
     *
     * @param locator tıklanacak elementin locator bilgisi
     */
    protected void click(By locator) {
        wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        ).click();
    }

    /**
     * Metin alanını temizleyip verilen değeri yazar.
     *
     * @param locator yazı yazılacak element
     * @param text yazılacak metin
     */
    protected void type(By locator, String text) {

        WebElement element = waitForVisibility(locator);

        element.click();
        element.clear();

        /*
         * Metni tek seferde göndermek yerine karakter karakter yazıyoruz.
         * Bazı iOS/React Native alanlarında sendKeys metni çok hızlı
         * gönderdiğinde karakter atlayabiliyor.
         */
        for (char character : text.toCharArray()) {
            element.sendKeys(String.valueOf(character));

            try {
                Thread.sleep(100);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();

                throw new IllegalStateException(
                        "Metin yazılırken işlem kesildi.",
                        exception
                );
            }
        }
    }

    /**
     * Elementin görünür olup olmadığını kontrol eder.
     *
     * @param locator kontrol edilecek element
     * @return element görünürse true
     */
    protected boolean isDisplayed(By locator) {

        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (Exception exception) {
            return false;
        }
    }

    /**
     * Element üzerindeki metni döndürür.
     */
    protected String getText(By locator) {
        return waitForVisibility(locator).getText();
    }
    protected List<WebElement> findElements(By locator) {
        return DriverManager.getDriver().findElements(locator);
    }
    /**
     * iOS ekranında aşağı doğru kaydırma yapar.
     */
    protected void scrollDown() {

        Map<String, Object> parameters = new HashMap<>();
        parameters.put("direction", "down");

        ((JavascriptExecutor) DriverManager.getDriver())
                .executeScript("mobile: scroll", parameters);
    }
    /**
     * Elementin şu anda ekranda bulunup bulunmadığını hızlıca kontrol eder.
     */
    protected boolean isElementPresent(By locator) {
        return !DriverManager.getDriver()
                .findElements(locator)
                .isEmpty();
    }
}