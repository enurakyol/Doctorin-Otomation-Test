Feature: Category Types

  Background:
    Given User is on the login page
    And User logs in successfully


  Scenario: Yeni eklemek
    When User clicks Catalog box
    When User clicks Add New button
    And User types "Kalpol" into textbox
    And User clicks Save button on Definitions form
    And User types "Kalpol" into the Name text box
    When User clicks search icon
    Then User should see toast message "Başarıyla oluşturuldu"


  Scenario: düzenlemek
    When User clicks Catalog box
    And User types "Kalpol" into the Name text box
    And User clicks search icon
    When User opens action menu for "Kalpol"
    And User clicks Edit button in action menu
    When User opens Category Types dropdown
    And User selects "Dahiliye" from Departments
    And User click dialog header
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"


  Scenario: yeni eklenen kategori tipini silmek
    When User clicks Catalog box
    And User types "Kalpol" into the Name text box
    And User clicks search icon
    When User opens action menu for "Kalpol"
    And User clicks Delete button
    And User clicks Yes button
    Then User should see toast message "Kategori başarıyla silindi"



