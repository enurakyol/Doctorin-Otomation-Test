Feature: Dashboard navigation

  Scenario: User navigates to Medical Procedures page
    Given User is on the login page
    And User logs in successfully
    When User clicks Medical Procedures box
    Then User should be on Medical Procedures page