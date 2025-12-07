Feature: Hasta Kabul - Hasta Arama
  Background:
    Given User is on the login page
    And User logs in successfully

  Scenario:Hasta arama
    When User clicks Hasta Kabul menu
    And User clicks patient search menu
    When User clicks filter icon
    When User opens Etiketler multiselect
    And User selects "üye yakını" label from Etiketler
    And User clicks Apply button
    And User types "Merve" into Visit search box
    And User presses Enter in Visit search box
    And User clicks Visit Detail button


  Scenario: Yeni hasta eklemek
    When User clicks Hasta Kabul menu
    And User clicks patient search menu
    When User clicks Add New button
    And User types kimlik number "27984283814"
    And User types "evre" into Ad text box
    And User types "mai" into Soyad text box
    When User types "11082002" into Dogum Tarihi text box
    When User opens Cinsiyet dropdown
    And User selects gender "Kadın"
    When User types "5555555555" into Cep Telefonu text box
    When User types "aa@aaa.com" into Eposta text box
    And User clicks Save button on Definitions form
    And User opens Departman dropdown
    And User selects patient Departman "KBB"
    And User opens Doctor dropdown
    And User selects patient doctor "Uzm. Dr. Aykan BÜYÜKAYDIN"
    And User clicks Kaydet button main



  Scenario: aynı kimlik numarası ile yeni kişi eklemek
    When User clicks Hasta Kabul menu
    And User clicks patient search menu
    When User clicks Add New button
    And User types "beyza" into Ad text box
    And User types "atmaca" into Soyad text box
    When User types "11082002" into Dogum Tarihi text box
    When User opens Cinsiyet dropdown
    And User selects gender "Kadın"
    When User types "5555555555" into Cep Telefonu text box
    When User types "aa@aaa.com" into Eposta text box
    And User types kimlik number "84786123574"
    And User clicks Save button on Definitions form
    Then User should see toast message "Bu kimlik numarasına sahip bir hasta var!"


  Scenario: zorunlu alanlar boş bırakılmışken kaydetmek
    When User clicks Hasta Kabul menu
    And User clicks patient search menu
    When User clicks Add New button
    And User types "furkan" into Ad text box
    And User types "kartal" into Soyad text box
    And User clicks Kaydet button main
    Then User should see dogum tarihi required message


  Scenario: doğum tarihi geleceğe ayarlamak
    When User clicks Hasta Kabul menu
    And User clicks patient search menu
    When User clicks Add New button
    And User types "Furkan" into Ad text box
    And User types "kartal" into Soyad text box
    When User types kimlik number "54892223577"
    When User opens Cinsiyet dropdown
    And User selects gender "Erkek"
    When User types "5555555555" into Cep Telefonu text box
    When User types "aa@aaa.com" into Eposta text box
    When User types "11082040" into Dogum Tarihi text box
    And User clicks Save button on Definitions form
    Then User should see Lütfen geçerli bir doğum tarihi girin required message




