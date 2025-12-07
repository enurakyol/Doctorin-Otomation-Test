Feature: Muayene zorunlu alan

  Background:
    Given User is on the login page
    And User logs in successfully
    When User clicks Medical Procedures box

  Scenario: yeni zorunlu alan eklemek
    Then User should be on Medical Procedures page
    When User clicks Definitions menu
    Then Definitions page should open
    When User clicks Examination is a mandatory field menu
    Then Examination is a mandatory field page should open
    When User clicks Add New button
    When User opens Departments dropdown
    When User selects "KBB" from Departments
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"


  Scenario: yeni zorunlu alanı düzenlemek
    Then User should be on Medical Procedures page
    When User clicks Definitions menu
    Then Definitions page should open
    When User clicks Examination is a mandatory field menu
    When User opens examination action menu for "KBB"
    And User clicks Edit button in action menu
    When User opens Departments dropdown
    When User selects "Dahiliye" from Departments
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"


  Scenario: yeni zorunlu alanı silemk
    Then User should be on Medical Procedures page
    When User clicks Definitions menu
    Then Definitions page should open
    When User clicks Examination is a mandatory field menu
    When User opens examination action menu for "KBB"
    And User clicks Delete button
    And User clicks Yes button
    Then User should see toast message "Başarıyla silindi"

