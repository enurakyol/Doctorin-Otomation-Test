Feature:Hasta Kabul - etiket

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: Etilet yeni ekelemk
    When User clicks Hasta Kabul menu
    When User clicks Tanimlar menu
    When User clicks Etiketler menu
    When User clicks Add New button
    And User types "Gizli" into Baslik
    And User opens Renk dropdown
    And User selects "green" color option
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"

  Scenario: Etiket düzenlemek ve arama yapmak
    When User clicks Hasta Kabul menu
    When User clicks Tanimlar menu
    When User clicks Etiketler menu
    And User types "Gizli" into the Name text box
    And User clicks search icon
    When User opens action menu for "Gizli"
    And User clicks Edit button in action menu
    And User types "Kimlik saklı" into Aciklama text box
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"


  Scenario: Etiket silmek ve filtre yapmak
    When User clicks Hasta Kabul menu
    When User clicks Tanimlar menu
    When User clicks Etiketler menu
    When User clicks filter icon
    And User types "gizli" into Baslik textbox
    And User clicks Apply button
    When User opens action menu for "Gizli"
    When User clicks Delete button
    And User clicks Yes button
    Then User should see toast message "Başarıyla silindi"


