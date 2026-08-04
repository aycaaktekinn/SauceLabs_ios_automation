# SauceLabs iOS Test Automation

Swag Labs iOS uygulaması için geliştirilmiş mobil test otomasyon projesidir. Projede kullanıcı girişi, ürün işlemleri, ürün sıralama, sepete ürün ekleme ve uçtan uca alışveriş akışı otomatik olarak test edilmektedir.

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
- Appium Inspector

## Proje Özellikleri

- Başarılı kullanıcı girişi testi
- Hatalı şifre ile giriş kontrolü
- Ürün listesinin görüntülenmesi
- Ürün görünümünün değiştirilmesi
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
```

## Kullanılan Tasarım Yapısı

Projede Page Object Model kullanılmıştır. Her ekran için ayrı bir page sınıfı oluşturulmuştur:

```text
LoginPage
ProductsPage
ProductDetailsPage
CartPage
```

Bu sınıflar yalnızca ilgili ekranın locator ve işlem metotlarını içerir.

Cucumber adımları ise aşağıdaki step sınıflarında yönetilmektedir:

```text
LoginSteps
ProductSteps
CartSteps
```

Testlerin başlangıç ve bitiş işlemleri `Hooks` sınıfında, senaryoların çalıştırılması ise `TestRunner` sınıfında yönetilmektedir.

## Locator Yönetimi

Locator bilgileri Java sınıflarına doğrudan yazılmamıştır. Tüm locatorlar aşağıdaki JSON dosyasında tutulmaktadır:

```text
src/test/resources/locators/ios-locators.json
```

Örnek locator:

```json
{
  "loginPage": {
    "usernameInput": {
      "type": "accessibilityId",
      "value": "test-Username"
    }
  }
}
```

`LocatorReader` sınıfı JSON dosyasını okuyarak locator tipine göre uygun Appium locatorını oluşturur.

## Uygulama Dosyasının Projeye Eklenmesi

Swag Labs iOS uygulamasının `.app` dosyası GitHub reposuna dahil edilmemiştir.

Uygulama dosyası proje içerisindeki şu klasöre eklenmelidir:

```text
apps/
```

Uygulamanın yolu aşağıdaki dosyada tanımlanır:

```text
src/test/resources/config/config.properties
```

Örnek:

```properties
appPath=apps/iOS.Simulator.SauceLabs.Mobile.Sample.app
```

Bu değer `ConfigReader` tarafından okunur ve `DriverManager` sınıfında `XCUITestOptions` üzerinden Appium driver'a aktarılır. Böylece test başladığında uygulama iOS Simulator üzerinde yüklenir ve açılır.

## Gereksinimler

Projeyi çalıştırabilmek için aşağıdaki araçların kurulu olması gerekir:

- Java 17 veya üzeri
- Maven
- Node.js
- Appium Server
- Appium XCUITest Driver
- Xcode
- iOS Simulator
- Appium Inspector
- Allure

## XCUITest Driver Kurulumu

```bash
appium driver install xcuitest
```

Kurulu driverları kontrol etmek için:

```bash
appium driver list --installed
```

## Appium Server Başlatma

Testleri çalıştırmadan önce Appium Server başlatılmalıdır:

```bash
appium
```

Varsayılan Appium Server adresi:

```text
http://127.0.0.1:4723
```

## Testlerin Çalıştırılması

Tüm testleri çalıştırmak için:

```bash
mvn clean test
```

Sadece TestRunner sınıfını çalıştırmak için:

```bash
mvn clean test -Dtest=TestRunner
```

IntelliJ üzerinden çalıştırmak için `TestRunner` sınıfı TestNG olarak çalıştırılabilir veya Maven panelinden `Lifecycle > test` seçilebilir.

## Tag Kullanımı

Belirli test grupları Cucumber tagleri ile çalıştırılabilir.

### Giriş testleri

```java
tags = "@login"
```

### Ürün testleri

```java
tags = "@product"
```

### Sepet testleri

```java
tags = "@cart"
```

### Uçtan uca test

```java
tags = "@e2e"
```

### Tüm test grupları

```java
tags = "@login or @product or @cart or @e2e"
```

`tags` satırı kaldırılırsa `features` klasöründeki bütün senaryolar çalıştırılır.

## Feature Dosyaları

```text
login.feature
products.feature
cart.feature
e2e.feature
```

## Uçtan Uca Test Akışı

```text
Uygulamayı aç
→ Kullanıcı adı ve şifreyi gir
→ LOGIN butonuna tıkla
→ PRODUCTS sayfasını doğrula
→ Ürün görünümünü değiştir
→ Ürünleri düşük fiyattan yükseğe sırala
→ İlk ürünü seç
→ Ürün detay ekranını aç
→ Ürünü sepete ekle
→ Sepet ikonuna tıkla
→ YOUR CART sayfasını doğrula
→ Seçilen ürünün sepette olduğunu doğrula
```

## Loglama

Projede SLF4J kullanılmıştır.

Test çalışırken aşağıdaki bilgiler loglanır:

- Senaryo adı
- Senaryo tagleri
- Driver oluşturma işlemi
- Kullanıcı giriş adımları
- Ürün ve sıralama işlemleri
- Sepet işlemleri
- Doğrulama sonuçları
- Senaryonun başarılı veya başarısız durumu
- Driver kapatma işlemi

Şifre bilgileri güvenlik nedeniyle loglara yazılmaz.

Log ayarları şu dosyada tutulmaktadır:

```text
src/test/resources/simplelogger.properties
```

## Cucumber Raporları

Testler çalıştırıldıktan sonra aşağıdaki Cucumber raporları oluşturulur:

```text
target/cucumber-report.html
target/cucumber-report.json
```

## Allure Report

Allure sonuç dosyaları aşağıdaki klasörde oluşur:

```text
target/allure-results
```

IntelliJ Maven panelinden raporu açmak için:

```text
Maven
→ Plugins
→ allure
→ allure:serve
```

Kalıcı rapor oluşturmak için:

```text
Maven
→ Plugins
→ allure
→ allure:report
```

Oluşturulan rapor proje ayarlarına göre aşağıdaki klasörlerden birinde bulunabilir:

```text
target/allure-report
```

veya:

```text
target/site/allure-maven-plugin
```

## Test Sonuçları

Projede toplam 7 test senaryosu başarıyla çalıştırılmıştır:

```text
Giriş işlemleri: 2 test
Ürün işlemleri: 2 test
Sepet işlemleri: 2 test
Uçtan uca alışveriş işlemleri: 1 test
```

Allure raporunda testlerin tamamı başarılı olarak görüntülenmiş ve yüzde 100 başarı elde edilmiştir.

## GitHub'a Dahil Edilmeyen Dosyalar

Aşağıdaki dosya ve klasörler `.gitignore` ile dışarıda bırakılmıştır:

```text
target/
.idea/
apps/
*.app
*.ipa
allure-results/
allure-report/
logs/
*.log
.env
```

## Proje Amacı

Bu projenin amacı iOS mobil uygulamalarda test otomasyonunun nasıl yapılandırıldığını uygulamalı olarak göstermektir.

Projede Appium, Cucumber, TestNG, Page Object Model, JSON tabanlı locator yönetimi, loglama ve raporlama yapıları birlikte kullanılmıştır.
## Kullanım Kılavuzu

Projenin kurulumu, yapılandırılması, çalıştırılması, raporların görüntülenmesi ve hata çözümleri için:

[Proje Kullanım Kılavuzu](USER_GUIDE.md)
