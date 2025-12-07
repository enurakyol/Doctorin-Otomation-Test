Feature: Finans - pos cihazı

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: Yeni eklemek
    When User clicks Finans box
    When User clicks Pos Devices menu
    When User clicks Add New button
    When User types "08" into Code text box
    When User types "Fibabanka" into Name text box
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"


  Scenario: düzenlemek
    When User clicks Finans box
    When User clicks Pos Devices menu
    And User types "Fibabanka" into the Name text box
    And User clicks search icon
    When User opens action menu for "08"
    And User clicks Edit button in action menu
    When User edits Name text box with "DünyaBank"
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"


  Scenario: pasif etmek , arama yapmak ve filtrelemek
    When User clicks Finans box
    When User clicks Pos Devices menu
    And User types "08" into the Name text box
    And User clicks search icon
    When User opens action menu for "07"
    And User clicks Deactivate button
    And User clicks Yes button
    When User clicks filter icon
    And User selects "Pasif" from Status filter
    And User clicks Apply button