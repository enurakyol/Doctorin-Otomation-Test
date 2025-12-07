Feature: Finans hesapları

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: yeni eklemek
    When User clicks Finans box
    When User clicks account page
    When User clicks Add New button
    And  User types "Ada" into textbox
    And User opens commercial Type dropdown
    When User selects "Bireysel" commercial Type
    When User types tax number "11111"
    When User types tax office "Beykoz"
    When User types URN "URN"
    When User opens E-Fatura scenario dropdown
    And User selects invoice scenario "Temel Fatura"
    When User expands Address section
    When User opens country dropdown
    When User filters country with "Türkiye"
    When User selects country "TÜRKİYE CUMHURİYETİ"
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"

  Scenario: düzenlemek, arama yapmak
    When User clicks Finans box
    When User clicks account page
    And User types "Ada" into the Name text box
    And User clicks search icon
    When User opens action menu for "Ada"
    And User clicks Edit button in action menu
    When User opens E-Fatura scenario dropdown
    And User selects invoice scenario "Ticari Fatura"
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"


  Scenario: pasif yapmak ve filtrelemek
    When User clicks Finans box
    When User clicks account page
    And User clicks search icon
    When User opens action menu for "Ada"
    And User clicks Deactivate button
    And User clicks Yes button
    When User clicks filter icon
   And User selects "Pasif" from Status filter
    And User clicks Apply button



