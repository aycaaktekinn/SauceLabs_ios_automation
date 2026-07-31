package com.saucelabs.ios.hooks;

import com.saucelabs.ios.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hooks {

    private static final Logger logger =
            LoggerFactory.getLogger(Hooks.class);

    @Before
    public void setUp(Scenario scenario) {

        logger.info("==================================================");
        logger.info("Senaryo başlatılıyor: {}", scenario.getName());
        logger.info("Senaryo etiketleri: {}", scenario.getSourceTagNames());

        DriverManager.createDriver();

        logger.info("iOS driver başarıyla oluşturuldu.");
    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            logger.error(
                    "Senaryo başarısız tamamlandı: {}",
                    scenario.getName()
            );
        } else {
            logger.info(
                    "Senaryo başarılı tamamlandı: {}",
                    scenario.getName()
            );
        }

        DriverManager.quitDriver();

        logger.info("Driver kapatıldı.");
        logger.info("==================================================");
    }
}