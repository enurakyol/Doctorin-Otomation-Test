Feature: Kaynaklar - departman

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: yeni eklemek
    When User clicks Kaynaklar
    When User clicks Add New button
    And  User types "4444" into textbox
    And User types department name "Psikoloji"
    When User opens Branch dropdown
    And User selects "Dahiliye" from Branch
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"



  Scenario: düzenlemek ve arama yapmak
    When User clicks Kaynaklar
    And User types "4444" into the Name text box
    And User clicks search icon
    When User opens action menu for "4444"
    And User clicks Edit button in action menu
    When User opens Branch dropdown
    And User selects "Kadın Doğum" from Branch
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"



  Scenario: silmek ve filtre yapmak
    When User clicks Kaynaklar
    And User types "4444" into the Name text box
    And User clicks search icon
    When User opens action menu for "4444"
    And User clicks Deactivate button
    And User clicks Yes button
    When User clicks filter icon
    And User selects "Pasif" from Status filter
    And User clicks Apply button













