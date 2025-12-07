Feature: Tıbbi işlemler

  Background:
    Given User is on the login page
    And User logs in successfully
    When User clicks Medical Procedures box


  Scenario:yeni eklemek ve arama yapmak
    Then User should be on Medical Procedures page
    When User clicks Definitions menu
    Then Definitions page should open
    When User clicks Add New button
    And User types "Kalpol" into the Name input box
    And User types "11111" into the Barcode input box
    And User selects "Normal" as prescription type
    And User clicks Save button on Definitions form
    And User types "Kalpol" into the Name text box
    When User clicks search icon

  Scenario: yeni eklenenin düzenlemek
    Then User should be on Medical Procedures page
    When User clicks Definitions menu
    Then Definitions page should open
    And User types "Kalpol" into the Name text box
    And User clicks search icon
    When User opens action menu for "Kalpol"
    And User clicks Edit button in action menu
    And User updates name to "KALPOL"
    And User clicks Save button on Edit form
    Then User should see toast message "Başarıyla kaydedildi"


  Scenario: yeni ekelne ürünü silemk ve filtre yapmak
    Then User should be on Medical Procedures page
    When User clicks Definitions menu
    Then Definitions page should open
    And User types "Kalpol" into the Name text box
    When User clicks search icon
    And User clicks three dots next to "KALPOL"
    And User clicks Deactivate button
    And User clicks Yes button
    When User clicks filter icon
    And User selects "Pasif" from Status filter
    And User clicks Apply button





