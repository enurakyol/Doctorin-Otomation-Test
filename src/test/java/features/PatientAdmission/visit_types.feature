Feature: Visit tipileri

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: Vizit tipi eklemek
    When User clicks Hasta Kabul menu
    When User clicks Tanimlar menu
    When User clicks Add New button
    And User types "Sağlık" into textbox
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"

  Scenario: eklenen vizit tipi düzenlemke
    When User clicks Hasta Kabul menu
    When User clicks Tanimlar menu
    When User opens action menu for "Sağlık"
    And User clicks Edit button in action menu
    When User opens Sistem Turu dropdown
    And User selects "Kontrol Muayenesi" as Sistem Turu
    And User clicks Save button on Definitions form
    When User clicks filter icon
    When User opens Sistem Turu dropdown
    And User selects "Kontrol Muayenesi" as Sistem Turu
    And User clicks Apply button


  Scenario: Vizit tipini pasif yapmak
    When User clicks Hasta Kabul menu
    When User clicks Tanimlar menu
    And User types "Sağlık" into the Name text box
    When User clicks search icon
    And User clicks three dots next to "Sağlık"
    And User clicks Deactivate button
    And User clicks Yes button
    When User clicks filter icon
    And User selects "Pasif" from Status filter
    And User clicks Apply button
