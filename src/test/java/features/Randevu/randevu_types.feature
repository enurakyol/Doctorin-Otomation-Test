Feature: Randevu tpileri

  Background:
    Given User is on the login page
    And User logs in successfully
    When User clicks Randevu button
    When User clicks Tanımlar button

  Scenario: Randevu tipi eklemek
    When User clicks Add New button
    And User types "akşam seansı" into Ad text box
    And User opens Renk dropdown
    And User selects "green" color option
    When User opens Tip dropdown
    And User selects "Kontrol Muayenesi" as Sistem Turu
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"


  Scenario: Randevu tipini düzenlemek
    And User types "akşam seansı" into the Name text box
    And User clicks search icon
    When User opens action menu for "akşam seansı"
    And User clicks Edit button in action menu
    And User opens Renk dropdown
    And User selects "red" color option
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"


  Scenario: Randevu tipi filtrelemek ve arama yapmak
    When User clicks filter icon
    And User types "akşam seansı" into Ad text box
    And User opens Renk dropdown
    And User selects "red" color option
    And User clicks Apply button
    When User opens action menu for "akşam seansı"
    When User clicks Deactivate button
    And User clicks Yes button
    When User clicks filter icon
    And User selects "Pasif" from Status filter
    And User clicks Apply button