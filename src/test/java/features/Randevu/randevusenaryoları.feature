Feature: Randevu senaryoları

  Background:
    Given User is on the login page
    And User logs in successfully
    When User clicks Randevu button
    And User clicks Filter button
    And User Open Sube Dropdown




  Scenario: Yeni randevu eklemek - ikincil kaynak, hizmet ögesi, otomatik servis
    And User selects "Çankaya" from Branch
    And User Open departman Dropdown on randevu
    And User selects "Dahiliye" from Branch
    And User Open kaynaklar on randevu
    And User selects doctor "Uzm. Dr. Aykan BÜYÜKAYDIN"
    And User clicks Accept button
    When User clicks calendar Open button
    And User clicks today
    And User selects appointment date "14 Tem 2029"
    And User clicks an empty appointment slot
    And User clicks Yes button
    When User searches patient "Taha Ulu"
    And User selects patient "TAHA ULU"
    When User opens secondary source dropdown
    And User selects secondary source "iğne"
    And User opens service items dropdown
    And User selects service item "Diyabet"
    And User selects start time "15:00"
    And User clicks date picker icon randevu
    And User clicks randevu today button
    And User clicks date picker icon randevu
    And User selects date randevu "14 Tem 2029"
    And User clicks Save button Randevu
    And User opens appointment for "TAHA ULU" at "15:00 - 15:30"
    And User clicks check-in button
    And User opens appointment for "TAHA ULU" at "15:00 - 15:30"
    And User clicks admission button
    When User opens Kurum dropdown
    And User selects Kurum "MEDİPOL"
    When User opens Etiket dropdown
    When User selects Etiket "Üye"
    And User presses Enter in Visit label box
    When User clicks Hasta Kabul save button
    Then User should see toast message "Sadece bugün tarihli randevulara vizit oluşturulabilir!"



  Scenario: Geçmiş bir tarihe randevu vermke
    And User selects "Çankaya" from Branch
    And User Open departman Dropdown on randevu
    And User selects "Dahiliye" from Branch
    And User Open kaynaklar on randevu
    And User selects doctor "Uzm. Dr. Aykan BÜYÜKAYDIN"
    And User clicks Accept button
    When User clicks calendar Open button
    And User clicks today
    And User selects appointment date "10 Tem 2023"
    And User clicks an empty appointment slot
    Then User should see toast message "Geçmiş tarihe randevu alınamaz!"


  Scenario: aynı hasta, aynı dr, aynı slot için farklı şubelerde randevu vermek
    And User selects "Altındağ" from Branch
    And User Open departman Dropdown on randevu
    And User selects "Dahiliye" from Branch
    And User Open kaynaklar on randevu
    And User selects doctor "Uzm. Dr. Aykan BÜYÜKAYDIN"
    And User clicks Accept button
    When User clicks calendar Open button
    And User clicks today
    And User selects appointment date "10 Tem 2030"
    And User clicks an empty appointment slot
    And User clicks Yes button
    When User searches patient "Taha Ulu"
    And User selects patient "TAHA ULU"
    And User selects start time "17:00"
    And User clicks date picker icon randevu
    And User clicks randevu today button
    And User clicks date picker icon randevu
    And User selects date randevu "10 Tem 2030"
    And User clicks Save button Randevu
    And User clicks Filter button
    And User Open Sube Dropdown
    And User selects "Çankaya" from Branch
    And User clicks Accept button
    And User clicks an empty appointment slot
    And User clicks Yes button
    When User searches patient "Taha Ulu"
    And User selects patient "TAHA ULU"
    And User selects start time "17:00"
    And User clicks date picker icon randevu
    And User clicks randevu today button
    And User clicks date picker icon randevu
    And User selects date randevu "10 Tem 2030"
    And User clicks Save button Randevu
    Then User should see toast message "Hastanın aynı tarihlerde farklı randevusu var!"


  Scenario: kadın doğum için eklenen cinsiyet kuralına göre randevu vermek
    And User selects "Çankaya" from Branch
    And User Open departman Dropdown on randevu
    And User selects "Kadın Doğum" from Branch
    And User Open kaynaklar on randevu
    And User selects doctor "Ultrason"
    And User clicks Accept button
    When User clicks calendar Open button
    And User clicks today
    And User selects appointment date "10 Tem 2029"
    And User clicks an empty appointment slot
    And User clicks Yes button
    When User searches patient "Ali Veli"
    And User selects patient "ALİ VELİ"
    And User selects start time "15:00"
    And User clicks date picker icon randevu
    And User clicks randevu today button
    And User clicks date picker icon randevu
    And User selects date randevu "10 Tem 2029"
    And User clicks Save button Randevu
    Then User should see toast message "Hastanın cinsiyeti bu departmandan randevu almak için uygun değildir."



  Scenario: check-in düzenle ve sil
    And User selects "Çankaya" from Branch
    And User Open departman Dropdown on randevu
    And User selects "Dahiliye" from Branch
    And User Open kaynaklar on randevu
    And User selects doctor "Uzm. Dr. Aykan BÜYÜKAYDIN"
    And User clicks Accept button
    When User clicks calendar Open button
    And User clicks today
    And User selects appointment date "10 Tem 2027"
    And User clicks an empty appointment slot
    And User clicks Yes button
    When User searches patient "Taha Ulu"
    And User selects patient "TAHA ULU"
    And User selects start time "14:00"
    And User clicks date picker icon randevu
    And User clicks randevu today button
    And User clicks date picker icon randevu
    And User selects date randevu "10 Tem 2027"
    And User clicks Save button Randevu
    And User opens appointment for "TAHA ULU" at "14:00 - 14:30"
    And User clicks check-in button
    And User opens appointment for "TAHA ULU" at "14:00 - 14:30"
    When User clicks Edit button
    When User opens secondary source dropdown
    And User selects secondary source "iğne"
    And User clicks Save button Randevu
    And User opens appointment for "TAHA ULU" at "14:00 - 14:30"
    When User clicks Delete button check in
    When User opens reject reason dropdown
    And User selects reject reason "Hasta gelmedi"
    And User clicks OK button



  Scenario: yeni hasta ile randevu
    And User selects "Çankaya" from Branch
    And User Open departman Dropdown on randevu
    And User selects "Dahiliye" from Branch
    And User Open kaynaklar on randevu
    And User selects doctor "Uzm. Dr. Aykan BÜYÜKAYDIN"
    And User clicks Accept button
    When User clicks calendar Open button
    And User clicks today
    And User selects appointment date "10 Tem 2027"
    And User clicks an empty appointment slot
    And User clicks Yes button
    When User searches patient "Ekis"
    And User clicks New Patient button
    And User types "Ekis" into Ad text box
    And User types "Ekin" into Soyad text box
    And User opens Rule Gender dropdown
    And User selects gender "Erkek"
    When User types "11082002" into Dogum Tarihi text box
    And User clicks Save button Randevu
    And User types "5555555555" into Cep Telefonu text box
    And User clicks Save button Randevu



  Scenario: dr etkinlik ve aynı slot için randevu vermke (randevu oluşmamalı fakat randevu oluşuyor)
    And User selects "Çankaya" from Branch
    And User Open departman Dropdown on randevu
    And User selects "Dahiliye" from Branch
    And User Open kaynaklar on randevu
    And User selects doctor "Uzm. Dr. Aykan BÜYÜKAYDIN"
    And User clicks Accept button
    When User clicks calendar Open button
    And User clicks today
    And User selects appointment date "10 Tem 2029"
    And User clicks an empty appointment slot
    And User clicks Yes button
    And User clicks Etkinlik tab
    And User selects start time "15:00"
    And User opens end time dropdown on work schedule
    And User selects "16:00" as work end time
    And User clicks Save button on Definitions form
    And User clicks an empty appointment slot
    And User clicks Yes button
    When User searches patient "Taha Ulu"
    And User selects patient "TAHA ULU"
    And User clicks date picker icon randevu
    And User clicks randevu today button
    And User clicks date picker icon randevu
    And User selects date randevu "10 Tem 2029"
    And User selects start time "15:00"
    And User clicks Save button Randevu


  Scenario: Tekrarlı etkinlik vermek ve etkinliği silemk
    And User selects "Çankaya" from Branch
    And User Open departman Dropdown on randevu
    And User selects "Dahiliye" from Branch
    And User Open kaynaklar on randevu
    And User selects doctor "Uzm. Dr. Aykan BÜYÜKAYDIN"
    And User clicks Accept button
    When User clicks calendar Open button
    And User clicks today
    And User selects appointment date "17 Tem 2029"
    And User clicks an empty appointment slot
    And User clicks Yes button
    And User clicks Etkinlik tab
    And User selects start time "10:00"
    And User opens end time dropdown on work schedule
    And User selects "11:00" as work end time
    When User opens Repeat dropdown
    And User selects repeat type "Günlük"
    And User types 3 into Adet field
    And User types description "deneme"
    And User clicks Save button on Definitions form
    And User clicks Save button in repeat
    When User clicks the appointment event for "10:00 - 11:00"
    When User clicks delete appointment button
    When User clicks All Events button
    And User clicks OK button
    Then User should see toast message "Tüm kapamalar başarıyla silindi."







    

