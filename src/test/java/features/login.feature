Feature: Tenant switch

  Scenario: User switches tenant
    Given User is on the login page
    When User clicks the change button
    And User types "Hacettepe" into the tenant input box
    And User clicks Save button
    And User types "Test" into the user name input box
    And User types "Test123*" into the password input box
    And User clicks Login button

