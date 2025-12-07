Feature: Finans - kurumlar

  Background:
    Given User is on the login page
    And User logs in successfully


  Scenario: Yeni eklemek
    When User clicks Finans box
    When User clicks Add New button
    And  User types "Ada" into textbox
    When User opens account dropdown
    When User selects "Ankara EAH" hospital
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"

  Scenario: düzenlemek
    When User clicks Finans box
    And User types "Ada" into the Name text box
    And User clicks search icon
    When User opens action menu for "Ada"
    And User clicks Edit button in action menu
    When User opens account dropdown
    When User selects "Vatan Hastanesi" hospital
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"

  Scenario: pasif etmek ve filtrelemek
    When User clicks Finans box
    And User types "Ada" into the Name text box
    And User clicks search icon
    When User opens action menu for "Ada"
    And User clicks Deactivate button
    And User clicks Yes button
    When User clicks filter icon
    And User selects "Pasif" from Status filter
    And User clicks Apply button






