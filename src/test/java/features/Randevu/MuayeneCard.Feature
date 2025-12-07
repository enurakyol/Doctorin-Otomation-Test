Feature: Muayene Kartı

  Background:
    Given User is on the login page
    And User logs in successfully



  Scenario: Muayene Formu eklemek
    When User clicks Hasta Kabul menu
    And User clicks patient search menu
    And User clicks filter icon
    And User clicks Clear button
    And User clicks Apply button
    And User types "TAHA ULU" into Visit search box
    And User presses Enter in Visit search box
    And User clicks Visit Detail button
    When User clicks the Muayene link
    And User clicks the add button
    When User clicks the Muayene Form button
    When User types "Şikayet metni" into Complaint field
    And User types "Geçmiş metni" into History field
    And User types "Muayene metni" into Examination field
    And User clicks the Add Vital button
    And User clicks Yes button
    When User enters "38.5" into Body Temperature field
    And User enters "120" into Systolic field
    And User enters "98" into SPO2 field
    And User enters "80" into Diastolic field
    And User enters "72" into Heart Rate field
    When User saves vital values
    #When User clicks the pre-diagnosis search icon
    #And User selects "Y90.2 - 40-59 Mg/100 Ml Kan Alkol Düzeyi" from pre-diagnosis list
    When User clicks the Prescription add button
    And User searches "% 5 DEKSTROZ LAKTATLI RINGER SOLUSYONU 500 ML(SETLI) (8699508690190)" in drug search
    And User selects "% 5 DEKSTROZ LAKTATLI RINGER SOLUSYONU 500 ML(SETLI) (8699508690190)" from drug list
    And User clicks the Special Drugs tab
    And User searches "bebek mama" in special drug search
    And User selects "bebek mama" from special drug list
    When User clicks the Save button Reçete
    When User types "Tedavi planı metni" into Treatment Plan field
    And User clicks "Evet" for Pain
    And User selects "Sakin" as psychological state
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"



  Scenario: Ameliyat Raporu eklmeke
    When User clicks Hasta Kabul menu
    And User clicks patient search menu
    And User clicks filter icon
    And User clicks Clear button
    And User clicks Apply button
    And User types "TAHA ULU" into Visit search box
    And User presses Enter in Visit search box
    And User clicks Visit Detail button
    When User clicks the Muayene link
    And User clicks the add button
    When User clicks the Surgery Report button
    When User clicks the surgery time icon
    And User selects "14:00" as surgery time
    When User clicks date picker icon
    And User selects appointment date "19 Tem 2030"
    When User types "Ameliyat ekibi metni" into Surgery Team field
    And User types "Ameliyat Öncesi Tanısı" into Pre-op diagnosis field
    And User types "Ameliyat Sonrası Tanısı" into Post-op diagnosis field
    And User types "Numuneler metni" into Samples Taken field
    And User types "Komplikasyon metni" into Perioperative complications field
    And User types "Kaybedilen ve Transfüzyon Yapılan Kan Miktar" into Blood loss and transfusion field
    And User types "Ameliyatta Konulan Dren" into Drains
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"



  Scenario: Basın Değerlendirme eklemek, Şablok olarak kaydetmek,
  şablonu kullanmak aynı zamanda imza ekmelek imzayı kaldırıp raporu silmek
    When User clicks Hasta Kabul menu
    And User clicks patient search menu
    And User clicks filter icon
    And User clicks Clear button
    And User clicks Apply button
    And User types "TAHA ULU" into Visit search box
    And User presses Enter in Visit search box
    And User clicks Visit Detail button
    When User clicks the Muayene link
    And User clicks the add button
    And User clicks the Pressure Evaluation button
    When User checks the Cok Sinirli checkbox
    And User checks "Kısıtlı Hareketli" checkbox
    And User checks "Yatağa Bağımlı" checkbox
    And User checks "Yeterli Beslenme" checkbox
    And User checks "Sorunlu (Hareket etmek için büyük ölçüde yardım gerek)" checkbox
    And User checks "Potansiyel Sorunlu (Kendi kendine çok az hareket eder)" checkbox
    And User checks "Sorunsuz (Kendi kendine yatakta ve koltukta hareket edebilir)" checkbox
    And User clicks the Save Template button
    When User types "Genel Ameliyat Şablonu" into Template Name field
    And User clicks the Template Save button
    When User clicks the template open button
    And User selects the General Surgery Template
    And User clicks the Apply Template button
    When User clicks the Sign button
    When User clicks the lock icon button
    And User clicks the Apply Template button
    When User clicks the delete icon button
    And User clicks Yes button



  Scenario: Vucüt ölçüleri eklemk
    When User clicks Hasta Kabul menu
    And User clicks patient search menu
    And User clicks filter icon
    And User clicks Clear button
    And User clicks Apply button
    And User types "TAHA ULU" into Visit search box
    And User presses Enter in Visit search box
    And User clicks Visit Detail button
    When User clicks the Muayene link
    When User clicks the Body Measurements arrow button
    When User types "155" into Height field
    And User types "60" into Weight field
    And User clicks the Measurements Save button




  Scenario: ALerji eklemek ve silmek, Alıklanlıklar eklemke
    When User clicks Hasta Kabul menu
    And User clicks patient search menu
    And User clicks filter icon
    And User clicks Clear button
    And User clicks Apply button
    And User types "TAHA ULU" into Visit search box
    And User presses Enter in Visit search box
    And User clicks Visit Detail button
    When User clicks the Muayene link
    When User clicks the Allergies add button
    When User clicks the "Alerjiler" plus button
    When User clicks Allergy Type dropdown in form
    And User selects "Kimyasal" as Allergy Type
    And User clicks allergy name icon
    And User selects "Deterjan" as Allergy Name
    When User clicks the Ekle button
    And User clicks edit button
    And User clicks unlem button
    And User clicks the Guncelle button
    And User clicks delete button
    When User clicks the "Alışkanlıklar" plus button
    And User selects "Sigara" as Habit Name
    And User selects "Günde" as Habit Frequency Type
    And User types "3" into Habit Frequency
    And User selects "Paket" as Habit Usage Unit
    When User clicks Add Habits button
    When User closes patient history popup




  Scenario: Aşı eklmek
    When User clicks Hasta Kabul menu
    And User clicks patient search menu
    And User clicks filter icon
    And User clicks Clear button
    And User clicks Apply button
    And User types "TAHA ULU" into Visit search box
    And User presses Enter in Visit search box
    And User clicks Visit Detail button
    When User clicks the Muayene link
    When User opens Vaccine Schedule card
    And User clicks Add Vaccine button
    And User opens Vaccine dropdown
    And User selects "BCG AŞISI" from Vaccine list
    And User opens Dose dropdown
    And User selects "AŞININ BİRİNCİ DOZU" from Dose list
    And User clicks Vaccine Save button
    And User closes Vaccine Schedule dialog
















