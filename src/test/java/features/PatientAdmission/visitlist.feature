Feature: Vizit listesi

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: Vizit listesi filtrelemek
    When User clicks Hasta Kabul menu
    And User clicks Visit List menu
    When User opens date range picker
    And User selects "Bu Yıl" date range preset
    When User clicks filter icon
    When User opens Departmanlar dropdown
    And User selects "Dahiliye" as Departman
    And User clicks Apply button
    And User types "Yıldırım" into Visit search box
    And User presses Enter in Visit search box
    And User clicks Visit Detail button



