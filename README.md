# SauceLabs iOS Test Automation

Swag Labs iOS uygulaması için geliştirilmiş mobil test otomasyon projesidir. Projede kullanıcı girişi, ürün işlemleri, sıralama, sepete ürün ekleme ve uçtan uca alışveriş akışı otomatik olarak test edilmektedir.

## Kullanılan Teknolojiler

- Java 17
- Appium
- XCUITest
- Cucumber
- TestNG
- Maven
- Page Object Model
- JSON tabanlı locator yönetimi
- SLF4J loglama
- Allure Report
- iOS Simulator

## Proje Özellikleri

- Başarılı kullanıcı girişi testi
- Hatalı şifre ile giriş kontrolü
- Ürün listesinin görüntülenmesi
- Ürünlerin düşük fiyattan yüksek fiyata sıralanması
- Ürün detay sayfasının açılması
- Ürünün sepete eklenmesi
- Sepet sayfasının açıldığının doğrulanması
- Seçilen ürünün sepette bulunduğunun doğrulanması
- Uçtan uca alışveriş senaryosu
- Test adımlarının loglanması
- Cucumber HTML ve JSON raporları
- Allure test raporu

## Proje Yapısı

```text
SauceLabs_ios_automation
├── apps
│   └── iOS uygulama dosyası
├── src
│   ├── main
│   │   └── java
│   │       └── com.saucelabs.ios
│   │           ├── base
│   │           ├── driver
│   │           ├── pages
│   │           └── utils
│   └── test
│       ├── java
│       │   └── com.saucelabs.ios
│       │       ├── hooks
│       │       ├── runners
│       │       └── steps
│       └── resources
│           ├── config
│           ├── features
│           ├── locators
│           ├── allure.properties
│           └── simplelogger.properties
├── .gitignore
├── pom.xml
└── README.md
