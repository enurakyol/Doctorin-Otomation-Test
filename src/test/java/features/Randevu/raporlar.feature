Feature: Raporlar

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: Raporlar filtre - arama
    When User clicks Randevu button
    When User clicks Raporlar button
    And User opens date range picker
    And User selects "Bu Yıl" date range preset
    When User opens Durum multiselect
    When User selects "Bekliyor" status checkbox
    And User clicks filter icon
    And User opens Doctor dropdown
    And User selects doctor "Uzm. Dr. Aykan BÜYÜKAYDIN"
    And User clicks Apply button
    When User types "Test" in search box
    And User clicks search icon


  Scenario: özet rapor
    When User clicks Randevu button
    When User clicks Raporlar button
    When User clicks Özet Raporu button
    And User opens date range picker
    And User selects "Bu Yıl" date range preset









