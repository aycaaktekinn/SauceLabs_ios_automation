@e2e
Feature: Swag Labs uçtan uca alışveriş işlemleri

  @smoke @purchase
  Scenario: Kullanıcının ürünleri düşük fiyattan yükseğe sıralayarak bir ürünü sepete eklemesi
    Given Swag Labs iOS uygulaması açılır
    When Kullanıcı kullanıcı adı alanına "standard_user" yazar
    And Kullanıcı şifre alanına "secret_sauce" yazar
    And Kullanıcı LOGIN butonuna tıklar
    Then PRODUCTS sayfasının açıldığı doğrulanır

    When Kullanıcı görünüm butonuna tıklar
    And Kullanıcı sıralama butonuna tıklar
    And Kullanıcı "Price (low to high)" seçeneğini seçer

    And Kullanıcı listedeki ilk ürünü seçer

    When Kullanıcı ADD TO CART butonuna tıklar

    When Kullanıcı sepet ikonuna tıklar
    Then Sepet sayfasının açıldığı doğrulanır
    And Seçilen ürünün sepette bulunduğu doğrulanır