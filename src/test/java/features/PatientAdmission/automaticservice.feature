Feature: Hasta Kabul - Otomatik Servis

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: Otomatik seris Yeni eklemek
    When User clicks Hasta Kabul menu
    When User clicks Tanimlar menu
    And User clicks Otomatik Servis Ogesi Kurallari menu
    When User clicks Add New button
    When User opens Hizmet Ogesi dropdown
    And User selects "Sporcu Beslenmesi" as Hizmet Ogesi
    When User opens Departman dropdown
    And User selects "KBB" as Departman
    When User opens patient Doctor dropdown
    And User selects doctor "Uzm. Dr. Aykan BÜYÜKAYDIN"
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"



  Scenario: Otomatik sercis arama yapmak ve düzenlemek
    When User clicks Hasta Kabul menu
    When User clicks Tanimlar menu
    And User clicks Otomatik Servis Ogesi Kurallari menu
    And User types "Sporcu Beslenmesi" into the Name text box
    And User clicks search icon
    When User opens action menu for "Sporcu Beslenmesi"
    And User clicks Edit button in action menu
    When User opens Departman dropdown
    And User selects "Dahiliye" as Departman
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"



  Scenario: Otomatik servis silmek
    When User clicks Hasta Kabul menu
    When User clicks Tanimlar menu
    And User clicks Otomatik Servis Ogesi Kurallari menu
    And User types "Sporcu Beslenmesi" into the Name text box
    And User clicks search icon
    When User opens action menu for "Sporcu Beslenmesi"
    When User clicks Delete button
    And User clicks Yes button
    Then User should see toast message "Başarıyla silindi"



