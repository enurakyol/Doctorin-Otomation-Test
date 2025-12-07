Feature: tıbbi işlemler

  Background:
    Given User is on the login page
    And User logs in successfully
    When User clicks Medical Procedures box

  Scenario:iş listesi
    When User should be on Medical Procedures page
    When User opens date range picker
    And User selects "Bu Yıl" date range preset
    When User clicks filter icon
    When User clicks Clear button
    And User clicks Apply button
    When User should be on Medical Procedures page
    When User clicks Detail button


