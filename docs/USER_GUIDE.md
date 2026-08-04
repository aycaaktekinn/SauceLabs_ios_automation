# SauceLabs iOS Test Automation – Kullanım Kılavuzu

Bu kılavuz, Swag Labs iOS test otomasyon projesinin kurulumu, yapılandırılması, çalıştırılması, test sonuçlarının incelenmesi ve sık karşılaşılan sorunların çözümü için hazırlanmıştır.

---

## 1. Projenin Amacı

Bu proje, Swag Labs iOS uygulamasındaki temel kullanıcı akışlarını otomatik olarak test etmek amacıyla geliştirilmiştir.

Projede aşağıdaki işlemler test edilmektedir:

- Başarılı kullanıcı girişi
- Hatalı şifre ile giriş kontrolü
- Ürünler sayfasının açılması
- Ürün görünümünün değiştirilmesi
- Ürünlerin düşük fiyattan yüksek fiyata sıralanması
- Ürün detay sayfasının açılması
- Ürünün sepete eklenmesi
- Sepet sayfasının açılması
- Seçilen ürünün sepette olduğunun doğrulanması
- Uçtan uca alışveriş senaryosu

---

## 2. Kullanılan Teknolojiler

- Java 17 uyumluluğu
- Java 21 çalışma ortamı
- Maven
- Appium
- XCUITest
- Cucumber
- TestNG
- Page Object Model
- JSON tabanlı locator yönetimi
- SLF4J
- Allure Report
- Appium Inspector
- iOS Simulator

---

## 3. Proje Yapısı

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
├── README.md
└── USER_GUIDE.md
```

---

## 4. Temel Sınıfların Görevleri

### BasePage

Ortak element işlemlerini içerir.

Örnek görevleri:

- Element bulma
- Element bekleme
- Tıklama
- Metin alma
- Görünürlük kontrolü
- Scroll işlemleri

### DriverManager

Appium driver oturumunu yönetir.

Görevleri:

- XCUITest ayarlarını hazırlamak
- iOS driver oluşturmak
- Uygulamayı simulator üzerinde başlatmak
- Test sonunda driver oturumunu kapatmak

### ConfigReader

`config.properties` dosyasındaki ayarları okur.

### LocatorReader

`ios-locators.json` dosyasındaki locatorları okuyup uygun Appium locatorına dönüştürür.

### Page Sınıfları

Projede aşağıdaki Page Object sınıfları bulunur:

```text
LoginPage
ProductsPage
ProductDetailsPage
CartPage
```

Her sınıf yalnızca ilgili ekranın elementlerini ve işlemlerini yönetir.

### Step Definition Sınıfları

```text
LoginSteps
ProductSteps
CartSteps
```

Feature dosyalarındaki Gherkin adımlarını Java kodlarıyla eşleştirir.

### Hooks

Her senaryodan önce driver oluşturur, senaryo sonunda sonucu loglar ve driver oturumunu kapatır.

### TestRunner

Feature dosyalarının, step paketlerinin, rapor pluginlerinin ve tag filtrelerinin tanımlandığı çalıştırıcı sınıftır.

---

## 5. Gereksinimler

Projeyi çalıştırmadan önce aşağıdaki araçların kurulu olması gerekir:

- macOS
- Xcode
- iOS Simulator
- Java 17 veya üzeri
- Maven
- Node.js
- Appium
- XCUITest Driver
- Appium Inspector
- Allure

Sürümleri kontrol etmek için:

```bash
java -version
mvn -version
node -v
npm -v
appium -v
```

Kurulu Appium driverlarını görmek için:

```bash
appium driver list --installed
```

---

## 6. XCUITest Driver Kurulumu

XCUITest driver kurulu değilse:

```bash
appium driver install xcuitest
```

Kurulumdan sonra:

```bash
appium driver list --installed
```

komutuyla kontrol edilir.

---

## 7. Swag Labs Uygulamasının Projeye Eklenmesi

Swag Labs `.app` dosyası GitHub reposuna dahil edilmez.

Uygulama dosyası proje içindeki şu klasöre yerleştirilmelidir:

```text
apps/
```

Örnek dosya yolu:

```text
apps/iOS.Simulator.SauceLabs.Mobile.Sample.app
```

Uygulama yolu şu dosyada tanımlanır:

```text
src/test/resources/config/config.properties
```

Örnek:

```properties
platformName=iOS
automationName=XCUITest
deviceName=iPhone 15 Pro
platformVersion=17.0
appPath=apps/iOS.Simulator.SauceLabs.Mobile.Sample.app
appiumServerUrl=http://127.0.0.1:4723
```

`DriverManager`, bu yolu okuyup `XCUITestOptions` içindeki `setApp()` metoduna aktarır.

---

## 8. iOS Simulator Hazırlığı

Xcode açıldıktan sonra uygun bir simulator başlatılmalıdır.

Örnek:

```text
iPhone 15 Pro
iOS 17.0
```

Aktif simulatorları görmek için:

```bash
xcrun simctl list devices | grep Booted
```

Simulator açık değilse Xcode üzerinden veya Simulator uygulamasından başlatılabilir.

---

## 9. Appium Server Başlatma

Testlerden önce Appium Server çalıştırılmalıdır.

```bash
appium
```

Varsayılan adres:

```text
http://127.0.0.1:4723
```

Appium Server kapalıysa testler driver oturumu oluşturamaz.

---

## 10. Locator Yönetimi

Tüm locatorlar şu JSON dosyasında tutulur:

```text
src/test/resources/locators/ios-locators.json
```

Örnek:

```json
{
  "loginPage": {
    "usernameInput": {
      "type": "accessibilityId",
      "value": "test-Username"
    },
    "passwordInput": {
      "type": "accessibilityId",
      "value": "test-Password"
    },
    "loginButton": {
      "type": "accessibilityId",
      "value": "test-LOGIN"
    }
  }
}
```

Desteklenen locator tipleri proje yapısına göre şunlar olabilir:

```text
accessibilityId
id
xpath
className
iosPredicate
iosClassChain
```

Yeni bir locator eklenirken JSON yapısındaki virgül ve parantezlere dikkat edilmelidir.

---

## 11. Appium Inspector Kullanımı

Locator almak için:

1. iOS Simulator açılır.
2. Appium Server başlatılır.
3. Appium Inspector açılır.
4. Gerekli capability bilgileri girilir.
5. Session başlatılır.
6. Ekrandaki element seçilir.
7. Elementin `name`, `label`, `value` ve `type` bilgileri incelenir.
8. Uygun locator `ios-locators.json` dosyasına eklenir.

Tercih sırası genellikle şöyledir:

```text
accessibilityId
iosPredicate
iosClassChain
xpath
```

Kararlı ve okunabilir olduğu için mümkün olduğunda `accessibilityId` tercih edilir.

---

## 12. Feature Dosyaları

Feature dosyaları burada bulunur:

```text
src/test/resources/features
```

Projede kullanılan ana feature dosyaları:

```text
login.feature
products.feature
cart.feature
e2e.feature
```

### Login Testleri

- Başarılı giriş
- Hatalı şifre ile giriş kontrolü

### Product Testleri

- Ürün detay sayfasının açılması
- Ürünlerin düşükten yükseğe sıralanması

### Cart Testleri

- Ürünün sepete eklenmesi
- Ürünün sepette görüntülenmesi

### E2E Testi

Kullanıcı girişinden ürünün sepette doğrulanmasına kadar tüm akışı kapsar.

---

## 13. Test Akışı

Uçtan uca test şu adımları izler:

```text
Uygulamayı aç
→ Kullanıcı adı gir
→ Şifre gir
→ LOGIN butonuna tıkla
→ PRODUCTS sayfasını doğrula
→ Görünümü değiştir
→ Sıralama menüsünü aç
→ Price (low to high) seç
→ İlk ürünü seç
→ ADD TO CART butonuna tıkla
→ Sepet ikonuna tıkla
→ YOUR CART sayfasını doğrula
→ Sauce Labs Onesie ürününü sepette doğrula
```

---

## 14. Testlerin Çalıştırılması

### Tüm testleri çalıştırma

```bash
mvn clean test
```

### Sadece TestRunner çalıştırma

```bash
mvn clean test -Dtest=TestRunner
```

### IntelliJ üzerinden çalıştırma

- `TestRunner.java` açılır.
- Sınıfın yanındaki Run simgesine tıklanır.
- TestNG çalıştırma seçilir.

Alternatif olarak Maven panelinden:

```text
Lifecycle
→ clean
→ test
```

çalıştırılabilir.

---

## 15. Tag Kullanımı

`TestRunner.java` içindeki `tags` alanı ile belirli test grupları çalıştırılabilir.

### Login testleri

```java
tags = "@login"
```

### Product testleri

```java
tags = "@product"
```

### Cart testleri

```java
tags = "@cart"
```

### E2E testi

```java
tags = "@e2e"
```

### Tüm ana test grupları

```java
tags = "@login or @product or @cart or @e2e"
```

`tags` satırı kaldırılırsa `features` klasöründeki tüm senaryolar çalışır.

---

## 16. Loglama

Projede SLF4J kullanılmaktadır.

Log ayarları:

```text
src/test/resources/simplelogger.properties
```

Loglanan bilgiler:

- Senaryo adı
- Senaryo etiketleri
- Driver oluşturma
- Login adımları
- Ürün işlemleri
- Sepet işlemleri
- Assertion sonuçları
- Senaryo başarı veya hata durumu
- Driver kapatma

Güvenlik nedeniyle şifre bilgisi loglara açık biçimde yazılmaz.

Örnek çıktı:

```text
INFO Hooks - Senaryo başlatılıyor
INFO LoginSteps - Kullanıcı adı alanı dolduruluyor
INFO ProductSteps - Sıralama seçeneği seçiliyor
INFO CartSteps - Seçilen ürün sepette bulundu
INFO Hooks - Senaryo başarılı tamamlandı
```

---

## 17. Cucumber Raporları

Test çalıştırıldığında aşağıdaki raporlar oluşur:

```text
target/cucumber-report.html
target/cucumber-report.json
```

HTML raporu tarayıcıda açılarak senaryolar ve adımlar görüntülenebilir.

---

## 18. Allure Report

Allure sonuç dosyaları burada oluşur:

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

Rapor klasörü proje ayarlarına göre aşağıdaki konumlardan birinde oluşabilir:

```text
target/allure-report
```

veya:

```text
target/site/allure-maven-plugin
```

Allure raporunda şu bilgiler görüntülenir:

- Toplam test sayısı
- Başarılı testler
- Başarısız testler
- Feature isimleri
- Senaryo süreleri
- Tag bilgileri
- Test adımları
- Hata detayları

---

## 19. Projedeki Test Sonuçları

Projede toplam 7 test senaryosu bulunmaktadır:

```text
Giriş işlemleri: 2 test
Ürün işlemleri: 2 test
Sepet işlemleri: 2 test
Uçtan uca alışveriş işlemleri: 1 test
```

Tüm testler tek çalıştırmada başarıyla tamamlanmış ve Allure raporunda yüzde 100 başarı oranı görülmüştür.

---

## 20. Sık Karşılaşılan Sorunlar

### Appium Server bağlantı hatası

Sebep:

- Appium Server çalışmıyor olabilir.
- Server adresi yanlış olabilir.

Çözüm:

```bash
appium
```

komutuyla server başlatılır ve `config.properties` içindeki URL kontrol edilir.

### Feature not found

Sebep:

- Feature dosyasının yolu yanlış olabilir.
- Dosya `../src/test/resources/features` altında olmayabilir.

Çözüm:

```java
features = "classpath:features"
```

kullanılmalıdır.

### UndefinedStepException

Sebep:

- Feature cümlesiyle step annotation birebir eşleşmiyordur.
- Step metodu henüz yazılmamıştır.

Çözüm:

Feature cümlesi ve annotation karşılaştırılır.

Örnek:

```gherkin
When Kullanıcı sepet ikonuna tıklar
```

```java
@When("Kullanıcı sepet ikonuna tıklar")
```

### Locator bulunamadı

Sebep:

- JSON içinde sayfa veya element adı eksik olabilir.
- Java tarafındaki isim JSON ile aynı değildir.

Çözüm:

```text
cartPage
selectedProductName
```

gibi anahtarların iki tarafta da birebir aynı olması sağlanır.

### ADD TO CART görünmüyor

Sebep:

- Buton ekranın aşağı kısmında kalabilir.

Çözüm:

`ProductDetailsPage` içinde önce tıklama denenir, görünmezse aşağı kaydırılıp tekrar tıklanır.

### Sepet ikonu tıklanmıyor

Sebep:

- Uygulamanın tıklama alanı ikonla tam örtüşmeyebilir.

Çözüm:

Projede çalışan özel tıklama yöntemi kullanılmalıdır. Normal `click()` yerine element veya koordinat tabanlı dokunma uygulanabilir.

### Testler iki kere çalışıyor

Sebep:

- `../target/test-classes` altında eski feature kopyaları kalmış olabilir.

Çözüm:

Maven panelinden:

```text
Lifecycle
→ clean
```

çalıştırılır.

### SLF4J provider uyarısı

Sebep:

- SLF4J implementation eksik olabilir.

Çözüm:

`../pom.xml` içinde `slf4j-simple` dependency bulunduğu kontrol edilir.

### Allure komutu bulunamadı

Sebep:

- Allure CLI kurulu olmayabilir.

Çözüm:

Maven plugin kullanılıyorsa IntelliJ Maven panelinden `allure:serve` çalıştırılabilir.

### Disk alanı yetersiz

Sebep:

- Homebrew veya Maven paketleri için yeterli alan olmayabilir.

Kontrol:

```bash
df -h /
```

Gereksiz Homebrew cache dosyaları temizlenebilir:

```bash
brew cleanup -s
```

---

## 21. GitHub'a Dahil Edilmeyen Dosyalar

Aşağıdaki dosya ve klasörler `../.gitignore` ile dışarıda bırakılır:

```text
target/
.idea/
apps/
*.app
*.ipa
allure-results/
allure-report/
test-output/
logs/
*.log
.env
config-local.properties
```

Swag Labs `.app` dosyası repoya eklenmediği için projeyi klonlayan kullanıcı uygulama dosyasını manuel olarak `../apps` klasörüne eklemelidir.

---

## 22. Projeyi GitHub'dan Çalıştırma

Repository klonlanır:

```bash
git clone REPOSITORY_URL
```

Proje klasörüne girilir:

```bash
cd SauceLabs_ios_automation
```

Bağımlılıklar yüklenir:

```bash
mvn clean install -DskipTests
```

Swag Labs `.app` dosyası `../apps` klasörüne eklenir.

`config.properties` içindeki simulator ve uygulama yolu kontrol edilir.

Appium Server başlatılır:

```bash
appium
```

iOS Simulator açılır.

Testler çalıştırılır:

```bash
mvn clean test
```

## 23. Sonuç

Bu proje ile iOS mobil test otomasyonunda aşağıdaki konular uygulamalı olarak gerçekleştirilmiştir:

- Appium ve XCUITest kurulumu
- iOS Simulator kullanımı
- Page Object Model
- Cucumber ve TestNG entegrasyonu
- JSON tabanlı locator yönetimi
- Pozitif ve negatif test senaryoları
- Uçtan uca mobil test
- SLF4J loglama
- Cucumber raporları
- Allure raporlama
- Maven ve GitHub kullanımı