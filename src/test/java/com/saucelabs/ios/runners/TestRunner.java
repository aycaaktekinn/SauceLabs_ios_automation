package com.saucelabs.ios.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * Cucumber feature dosyalarını TestNG üzerinden çalıştırır.
 */
@CucumberOptions(

        /*
         * Feature dosyalarının bulunduğu klasör.
         */
        features = "classpath:features",

        /*
         * Step Definition ve Hooks sınıflarının bulunduğu paketler.
         */
        glue = {
                "com.saucelabs.ios.steps",
                "com.saucelabs.ios.hooks"
        },

        /*
         * Terminal çıktısı ve Cucumber raporları.
         */
        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber-report.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },

        /*
         * Terminal çıktısındaki gereksiz karakterleri azaltır.
         */
        monochrome = true,
        tags = "@login or @product or @cart or @e2e"

        /*
         * Yalnızca @smoke etiketli senaryoları çalıştırır.
         * İleride bütün senaryolar çalıştırılacaksa bu satır kaldırılabilir.
         */

)
public class TestRunner extends AbstractTestNGCucumberTests {
}