Feature: Finans - Raporlar2

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: fatura listesi
    When User clicks Finans box
    And User clicks Raporlar menu
    When User opens date range picker
    And User selects "Bu Yıl" date range preset
    When User clicks filter icon
    And User types "1087" into Invoice No text box
    And User clicks Apply button
    When User opens action dropdown for invoice
    And User clicks Detayli Goruntule option
