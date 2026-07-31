@product
Feature: Swag Labs ürün işlemleri

  Background:
    Given Swag Labs iOS uygulaması açılır
    And Kullanıcı kullanıcı adı alanına "standard_user" yazar
    And Kullanıcı şifre alanına "secret_sauce" yazar
    And Kullanıcı LOGIN butonuna tıklar
    And PRODUCTS sayfasının açıldığı doğrulanır

  @productDetail
  Scenario: Kullanıcının ürün detay sayfasını açması
    When Kullanıcı "Sauce Labs Backpack" ürününe tıklar
    Then Ürün detay sayfasında "Sauce Labs Backpack" ürününün açıldığı doğrulanır

  @sorting
  Scenario: Ürünlerin düşük fiyattan yüksek fiyata sıralanması
    When Kullanıcı sıralama butonuna tıklar
    And Kullanıcı "Price (low to high)" seçeneğini seçer
    Then Listedeki ilk ürünün "Sauce Labs Onesie" olduğu doğrulanır