Feature: kategory

  Background:
    Given User is on the login page
    And User logs in successfully


  Scenario: yeni eklemek, düzenlemek ve silmek
    When User clicks Catalog box
    When User clicks Kategori menu
    When User opens action menu for department "Dahiliye"
    When User clicks Add button
    And User types service name "Ameliyat"
    And User clicks Save button on Edit form
    When User opens action menu for "Ameliyat"
    And User clicks Edit button in action menu
    When User opens Ust Grubu dropdown
    And User selects "Muayene" as Ust Grubu
    And User clicks Save button on Edit form
    When User opens action menu for "Ameliyat"
    And User clicks Delete button
    And User clicks Yes button
    Then User should see toast message "Kategori başarıyla silindi"




