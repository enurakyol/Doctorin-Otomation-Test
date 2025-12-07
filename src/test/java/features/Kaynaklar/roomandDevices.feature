Feature: Kaynakalar - oda ve cihaz

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: yeni eklemek
    When User clicks Kaynaklar
    When User clicks room and devices
    When User clicks Add New button
    And User types "Steteskop" into textbox
    When User opens Departments dropdown
    When User selects "Acil Servis" department in Resources page
    When User opens branch office dropdown
    When User selects "Altındağ" department in Resources page
    And User click dialog header
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"


  Scenario: düzenlemek ve filtrelemek
    When User clicks Kaynaklar
    When User clicks room and devices
    When User clicks filter icon
    When User opens Departments dropdown in room and devices
    When User selects "Acil Servis" department in Resources page
    And User clicks Apply button
    When User opens action menu for "Steteskop"
    And User clicks Edit button in action menu
    When User opens Departments dropdown
    When User selects "Aile Terapisti 2" department in Resources page
    And User clicks Save button on Definitions form
    When User clicks filter icon
    When User opens Departments dropdown in room and devices
    When User selects "Aile Terapisti 2" department in Resources page
    And User clicks Apply button


  Scenario: pasif etmek ve filtrelemek
    When User clicks Kaynaklar
    When User clicks room and devices
    When User clicks filter icon
    When User opens Departments dropdown in room and devices
    When User selects "Acil Servis" department in Resources page
    And User clicks Apply button
    When User opens action menu for "Steteskop"
    And User clicks Deactivate button
    And User clicks Yes button
    When User clicks filter icon
    When User opens status dropdown
    When User selects status "Pasif"
    And User clicks Apply button





