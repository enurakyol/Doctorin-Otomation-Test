Feature: hizmetler

  Background:
    Given User is on the login page
    And User logs in successfully


  Scenario: yeni eklemek
    When User clicks Catalog box
    And User clicks Services menu
    Then User should be on Services page
    When User clicks Add New button in service
    And User types service name "Antidepresan"
    When User opens Service Type dropdown
    And User selects "Muayene Hizmeti" from Service Type
    And User clicks Save button on Edit form


  Scenario: düzenlemek
    When User clicks Catalog box
    And User clicks Services menu
    Then User should be on Services page
    And User types "Antidepresan" into the Name text box
    And User presses Enter in Visit search box
    When User opens action menu for "Antidepresan"
    And User clicks Edit button in action menu
    When User types service price "1000"
    And User clicks Save button on Edit form
    Then User should see toast message "Servis Öğesi Başarıyla Güncellendi."


  Scenario: pasif yapmak ve filtrelemek
    When User clicks Catalog box
    And User clicks Services menu
    Then User should be on Services page
    And User types "Antidepresan" into the Name text box
    And User presses Enter in Visit search box
    When User opens action menu for "Antidepresan"
    And User clicks Deactivate button
    And User clicks Yes button
    When User clicks filter icon
    And User selects "Pasif" from Status filter
    And User clicks Apply button










