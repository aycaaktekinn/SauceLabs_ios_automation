package com.saucelabs.ios.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import java.io.IOException;
import java.io.InputStream;

/**
 * JSON dosyasında saklanan locator bilgilerini okur
 * ve Selenium/Appium tarafından kullanılabilecek By nesnesine dönüştürür.
 *
 * Böylece locator değerleri Page sınıflarının içine sabit olarak yazılmaz.
 */
public final class LocatorReader {

    /**
     * JSON dosyasındaki bütün locatorları tutan ana node.
     */
    private static final JsonNode ROOT_NODE;

    /*
     * Sınıf ilk kez kullanıldığında JSON dosyası yalnızca bir defa okunur.
     */
    static {
        ROOT_NODE = loadLocatorFile();
    }

    /**
     * Bu sınıf yardımcı sınıf olduğu için nesne oluşturulmasını engelleriz.
     */
    private LocatorReader() {
    }

    /**
     * ios-locators.json dosyasını classpath üzerinden okuyarak
     * JsonNode nesnesine dönüştürür.
     *
     * @return JSON dosyasının ana node değeri
     */
    private static JsonNode loadLocatorFile() {

        String filePath = "locators/ios-locators.json";

        try (InputStream inputStream =
                     LocatorReader.class
                             .getClassLoader()
                             .getResourceAsStream(filePath)) {

            if (inputStream == null) {
                throw new IllegalStateException(
                        "Locator dosyası bulunamadı: " + filePath
                );
            }

            ObjectMapper objectMapper = new ObjectMapper();

            return objectMapper.readTree(inputStream);

        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Locator dosyası okunurken hata oluştu: " + filePath,
                    exception
            );
        }
    }

    /**
     * Sayfa ve element adına göre locator bilgisini JSON'dan okur.
     *
     * Örnek:
     * LocatorReader.getLocator("loginPage", "usernameInput")
     *
     * @param pageName JSON içerisindeki sayfa adı
     * @param elementName JSON içerisindeki element adı
     * @return Selenium/Appium tarafından kullanılabilecek By locatorı
     */
    public static By getLocator(
            String pageName,
            String elementName
    ) {

        JsonNode elementNode = ROOT_NODE
                .path(pageName)
                .path(elementName);

        /*
         * Sayfa veya element JSON içerisinde bulunamazsa
         * anlaşılır bir hata oluşturuyoruz.
         */
        if (elementNode.isMissingNode()) {
            throw new IllegalArgumentException(
                    "Locator bulunamadı. Sayfa: "
                            + pageName
                            + ", element: "
                            + elementName
            );
        }

        String locatorType = elementNode
                .path("type")
                .asText();

        String locatorValue = elementNode
                .path("value")
                .asText();

        if (locatorType.isBlank() || locatorValue.isBlank()) {
            throw new IllegalArgumentException(
                    "Locator type veya value boş. Sayfa: "
                            + pageName
                            + ", element: "
                            + elementName
            );
        }

        return createBy(locatorType, locatorValue);
    }

    /**
     * JSON'dan okunan locator türünü uygun By nesnesine dönüştürür.
     *
     * @param locatorType accessibilityId, xpath, id gibi locator türü
     * @param locatorValue locatorın gerçek değeri
     * @return oluşturulan By nesnesi
     */
    private static By createBy(
            String locatorType,
            String locatorValue
    ) {

        return switch (locatorType.toLowerCase()) {

            case "accessibilityid" ->
                    AppiumBy.accessibilityId(locatorValue);

            case "id" ->
                    By.id(locatorValue);

            case "xpath" ->
                    By.xpath(locatorValue);

            case "classname" ->
                    By.className(locatorValue);

            case "iospredicate" ->
                    AppiumBy.iOSNsPredicateString(locatorValue);

            case "iosclasschain" ->
                    AppiumBy.iOSClassChain(locatorValue);

            default -> throw new IllegalArgumentException(
                    "Desteklenmeyen locator türü: " + locatorType
            );
        };
    }
}