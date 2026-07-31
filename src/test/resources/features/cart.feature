@cart
Feature: Swag Labs sepet işlemleri

  Background:
    Given Swag Labs iOS uygulaması açılır
    And Kullanıcı kullanıcı adı alanına "standard_user" yazar
    And Kullanıcı şifre alanına "secret_sauce" yazar
    And Kullanıcı LOGIN butonuna tıklar
    And PRODUCTS sayfasının açıldığı doğrulanır

  @addToCart
  Scenario: Sıralama sonrası ilk ürünün sepete eklenmesi
    When Kullanıcı görünüm butonuna tıklar
    And Kullanıcı sıralama butonuna tıklar
    And Kullanıcı "Price (low to high)" seçeneğini seçer
    And Kullanıcı listedeki ilk ürünü seçer
    And Kullanıcı ADD TO CART butonuna tıklar
    And Kullanıcı sepet ikonuna tıklar
    Then Sepet sayfasının açıldığı doğrulanır
    And Seçilen ürünün sepette bulunduğu doğrulanır

  @cartControl
  Scenario: Sepete eklenen ürünün sepet sayfasında görüntülenmesi
    When Kullanıcı görünüm butonuna tıklar
    And Kullanıcı sıralama butonuna tıklar
    And Kullanıcı "Price (low to high)" seçeneğini seçer
    And Kullanıcı listedeki ilk ürünü seçer
    And Kullanıcı ADD TO CART butonuna tıklar
    And Kullanıcı sepet ikonuna tıklar
    Then Sepet sayfasının açıldığı doğrulanır
    And Seçilen ürünün sepette bulunduğu doğrulanır