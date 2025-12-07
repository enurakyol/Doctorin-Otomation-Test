Feature: Rule

  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario: yeni kural
    When User clicks Randevu button
    When User clicks Tanımlar button
    When User clicks Kurallar button
    When User clicks Add New button
    When User opens Appointment Rule Type dropdown
    And User selects "Cinsiyet" as Appointment Rule Type
    When User opens Rule Gender dropdown
    And User selects "Kadın" as Rule Gender
    When User opens Departman dropdown
    And User selects "KBB" as Departman
    And User types "Bu kural, yalnızca seçilen cinsiyetteki hastalar için randevu oluşturulmasına izin verir." into Rule Description text box
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"


  Scenario: yeeni kuala düzenlemek ve arama
    When User clicks Randevu button
    When User clicks Tanımlar button
    When User clicks Kurallar button
    And User types "Cinsiyet" into the Name text box
    And User clicks search icon
    When User opens action menu for "Cinsiyet"
    And User clicks Edit button in action menu
    When User opens Departman dropdown
    And User selects "Dahiliye" as Departman
    And User click dialog header
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"

  Scenario: yeni kural silmek ve filtre
    When User clicks Randevu button
    When User clicks Tanımlar button
    When User clicks Kurallar button
    When User clicks filter icon
    When User opens Departman dropdown
    And User selects "KBB" as Departman
    And User clicks Apply button
    When User opens action menu for "Cinsiyet"
    When User clicks Delete button
    And User clicks Yes button
    Then User should see toast message "Başarıyla silindi"

