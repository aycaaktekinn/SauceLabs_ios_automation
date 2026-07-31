package com.saucelabs.ios.driver;

import com.saucelabs.ios.utils.ConfigReader;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * iOS testlerinde kullanılacak IOSDriver nesnesini oluşturur,
 * test sınıflarına verir ve test sonunda kapatır.
 */
public final class DriverManager {

    /**
     * Aktif driver nesnesini tutar.
     *
     * ThreadLocal kullanmamızın sebebi ileride testleri paralel
     * çalıştırmak istersek her testin kendi driver'ına sahip olmasını
     * sağlamaktır.
     */
    private static final ThreadLocal<IOSDriver> DRIVER = new ThreadLocal<>();

    /**
     * Bu sınıf yalnızca yardımcı metotlar içerdiği için
     * nesnesinin oluşturulmasını engelliyoruz.
     */
    private DriverManager() {
    }

    /**
     * Yerel Appium sunucusuna bağlanarak yeni bir iOS driver oluşturur.
     */
    public static void createDriver() {

        if (DRIVER.get() != null) {
            throw new IllegalStateException(
                    "Driver zaten oluşturulmuş durumda."
            );
        }

        /*
         * XCUITestOptions, iOS otomasyonu için gerekli ayarları
         * Appium sunucusuna göndermemizi sağlar.
         */
        XCUITestOptions options = new XCUITestOptions();

        /*
         * Test edilecek işletim sistemini belirtiyoruz.
         */
        options.setPlatformName(
                ConfigReader.getProperty("platform.name")
        );

        /*
         * iOS otomasyonunda kullanılacak sürücü XCUITest'tir.
         */
        options.setAutomationName(
                ConfigReader.getProperty("automation.name")
        );

        /*
         * Kullanacağımız iOS Simulator adı.
         */
        options.setDeviceName(
                ConfigReader.getProperty("device.name")
        );

        /*
         * Açık olan simulator'ın benzersiz cihaz kimliği.
         * Bu sayede Appium doğru simulator'ı seçer.
         */
        options.setUdid(
                ConfigReader.getProperty("device.udid")
        );

        /*
         * Test edilecek .app dosyasının bilgisayardaki tam yolu.
         */
        options.setApp(
                ConfigReader.getProperty("app.path")
        );

        /*
         * false olduğunda uygulama verileri test öncesinde temizlenebilir.
         * Böylece test daha temiz bir başlangıç durumunda çalışır.
         */
        options.setNoReset(
                ConfigReader.getBoolean("no.reset")
        );

        /*
         * Appium'a bir süre yeni komut gelmezse oturumun kapanacağı süre.
         */
        options.setNewCommandTimeout(
                Duration.ofSeconds(
                        Integer.parseInt(
                                ConfigReader.getProperty(
                                        "new.command.timeout"
                                )
                        )
                )
        );

        try {
            /*
             * Yerel Appium sunucusunun adresini config dosyasından alıyoruz.
             */
            URL appiumServerUrl = new URL(
                    ConfigReader.getProperty("appium.server.url")
            );

            /*
             * IOSDriver oluşturulduğu anda Appium'a yeni oturum isteği gider,
             * uygulama simulator'a kurulur ve açılır.
             */
            IOSDriver driver = new IOSDriver(
                    appiumServerUrl,
                    options
            );

            DRIVER.set(driver);

        } catch (MalformedURLException exception) {
            throw new IllegalStateException(
                    "Appium sunucu adresi geçersiz.",
                    exception
            );
        }
    }

    /**
     * Oluşturulan aktif driver nesnesini döndürür.
     */
    public static IOSDriver getDriver() {

        IOSDriver driver = DRIVER.get();

        if (driver == null) {
            throw new IllegalStateException(
                    "Driver oluşturulmadı. Önce createDriver() çağrılmalıdır."
            );
        }

        return driver;
    }

    /**
     * Test sonunda Appium oturumunu kapatır
     * ve ThreadLocal içerisindeki driver kaydını temizler.
     */
    public static void quitDriver() {

        IOSDriver driver = DRIVER.get();

        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}