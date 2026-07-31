@login
Feature: Swag Labs giriş işlemleri

  Background:
    Given Swag Labs iOS uygulaması açılır

  @smoke @positive
  Scenario: Standard kullanıcı ile başarılı giriş
    When Kullanıcı kullanıcı adı alanına "standard_user" yazar
    And Kullanıcı şifre alanına "secret_sauce" yazar
    And Kullanıcı LOGIN butonuna tıklar
    Then PRODUCTS sayfasının açıldığı doğrulanır

  @negative
  Scenario: Hatalı şifre ile giriş yapılamaması
    When Kullanıcı kullanıcı adı alanına "standard_user" yazar
    And Kullanıcı şifre alanına "wrong_password" yazar
    And Kullanıcı LOGIN butonuna tıklar
    Then Hatalı giriş uyarı mesajının görüntülendiği doğrulanır