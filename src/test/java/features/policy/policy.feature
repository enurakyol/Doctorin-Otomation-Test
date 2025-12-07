Feature: Poliçe

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: poliçe yeni eklemek
    When User clicks Poliçe menu
    When User clicks Add New button
    When User types "10.yıl" into Name text box
    When User types "antijen" into Service search box
    And User selects "antijen" service item
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"

  Scenario: poliçe düzenlemek
    When User clicks Poliçe menu
    And User types "10.yıl" into the Name text box
    And User clicks search icon
    When User opens action menu for "10.yıl"
    And User clicks Edit button in action menu
    When User types "Bireysel Terapi" into Service search box
    And User selects "Bireysel Terapi" service item
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"


  Scenario: poliçe silmek
    When User clicks Poliçe menu
    And User types "10.yıl" into the Name text box
    And User clicks search icon
    When User opens action menu for "10.yıl"
    And User clicks Delete button
    And User clicks Yes button
    Then User should see toast message "Başarıyla silindi"

