Feature: Finans - Raporlar

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: Ödeme listesi
    When User clicks Finans box
    And User clicks Raporlar menu
    And User clicks Odeme Listesi menu
    When User opens date range picker
    And User selects "Bu Yıl" date range preset
    When User opens action dropdown for invoice
    And User clicks Detayli Goruntule option


