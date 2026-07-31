package com.saucelabs.ios.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * config.properties dosyasındaki proje ayarlarını okumak için kullanılır.
 *
 * Bu sınıf sayesinde cihaz adı, platform sürümü veya uygulama adresi gibi
 * bilgileri Java sınıflarının içine tek tek yazmamıza gerek kalmaz.
 */
public final class ConfigReader {

    /**
     * config.properties içerisindeki bütün değerleri tutar.
     */
    private static final Properties PROPERTIES = new Properties();

    /*
     * Static blok, ConfigReader sınıfı ilk kez kullanıldığında yalnızca
     * bir defa çalışır.
     *
     * Böylece config.properties dosyası her getProperty çağrısında
     * tekrar tekrar okunmaz.
     */
    static {
        loadProperties();
    }

    /**
     * Bu sınıftan nesne oluşturulmasını engelliyoruz.
     *
     * ConfigReader yardımcı bir sınıftır. Metotları static olduğu için
     * new ConfigReader() şeklinde nesne oluşturmamız gerekmez.
     */
    private ConfigReader() {
    }

    /**
     * config.properties dosyasını classpath üzerinden okuyarak
     * PROPERTIES nesnesine yükler.
     */
    private static void loadProperties() {

        String filePath = "config/config.properties";

        /*
         * getResourceAsStream, dosyayı src/test/resources klasörü
         * içerisinden bulur.
         *
         * Maven çalıştığında resources klasörü classpath'e eklenir.
         */
        try (InputStream inputStream =
                     ConfigReader.class
                             .getClassLoader()
                             .getResourceAsStream(filePath)) {

            /*
             * Dosya bulunamazsa daha anlaşılır bir hata veriyoruz.
             */
            if (inputStream == null) {
                throw new IllegalStateException(
                        "Config dosyası bulunamadı: " + filePath
                );
            }

            /*
             * Dosyadaki anahtar-değer çiftlerini Properties nesnesine
             * yüklüyoruz.
             */
            PROPERTIES.load(inputStream);

        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Config dosyası okunurken hata oluştu: " + filePath,
                    exception
            );
        }
    }

    /**
     * Verilen anahtara karşılık gelen config değerini döndürür.
     *
     * Örnek:
     * ConfigReader.getProperty("platform.name")
     *
     * @param key config.properties içerisindeki anahtar
     * @return anahtara ait değer
     */
    public static String getProperty(String key) {

        String value = PROPERTIES.getProperty(key);

        /*
         * Anahtar bulunamazsa null dönmek yerine anlaşılır bir hata
         * oluşturuyoruz. Böylece yazım yanlışlarını daha kolay fark ederiz.
         */
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Config değeri bulunamadı veya boş: " + key
            );
        }

        return value.trim();
    }

    /**
     * true veya false şeklindeki config değerlerini boolean'a çevirir.
     *
     * Örnek:
     * ConfigReader.getBoolean("no.reset")
     *
     * @param key boolean değer içeren config anahtarı
     * @return true veya false
     */
    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(getProperty(key));
    }
}
