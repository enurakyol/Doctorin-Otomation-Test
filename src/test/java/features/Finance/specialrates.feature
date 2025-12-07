Feature: Finans- Özel kurlar

  Background:
    Given User is on the login page
    And User logs in successfully


  Scenario: yeni eklemek
    When User clicks Finans box
    When User clicks Custom Currency menu
    When User clicks Add New button
    When User opens Target Currency dropdown
    And User selects "USD" as Target Currency
    When User types "100" into Currency Rate input
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"

  Scenario: düzenlemek
    When User clicks Finans box
    When User clicks Custom Currency menu
    When User clicks filter icon
    When User selects source currency "USD"
    And User clicks Apply button
    When User opens action menu for "USD"
    And User clicks Edit button in action menu
    When User opens Target Currency dropdown
    And User selects "EUR" as Target Currency
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"


  Scenario: silmek ve filtrelemek
    When User clicks Finans box
    When User clicks Custom Currency menu
    When User clicks filter icon
    When User selects source currency "USD"
    And User clicks Apply button
    When User opens action menu for "USD"
    And User clicks Delete button
    And User clicks Yes button
    Then User should see toast message "Başarıyla silindi"

