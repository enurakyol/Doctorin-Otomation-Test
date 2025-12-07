Feature: Şube hesapları

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: şube hesapları filtrelemek
    When User clicks Finans box
    When User clicks  branch Account page
    And User types "Pusula" into the Name text box
    And User clicks search icon
    When User clicks filter icon
    And User selects "Pasif" from Status filter
    And User clicks Apply button

