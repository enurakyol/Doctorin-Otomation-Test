Feature: Randevu - Kaynakalar

  Background:
    Given User is on the login page
    And User logs in successfully
    When User clicks Randevu button
    When User clicks Tanımlar button
    When User clicks Kaynaklar button
    And User types "iğne" into Resources search box
    And User presses Enter in Visit search box
    And User clicks Edit button in kaynaklar


  Scenario: Kaynak üzerinden Kontrol Muayenesi ayarlarının düzenlenmesi
    And User clicks checkbox
    And User increases Kontrol Muayenesi numeric value
    And User opens multiselect for Kontrol Muayenesi
    And User selects all options in multiselect
    And User click dialog header
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"



  Scenario: Çalışma takvimi düzenlenmesi
    And User clicks Çalışma Takvimi tab
    When User clicks work calendar cell
    And User opens end time dropdown on work schedule
    And User selects "16:00" as work end time
    And User opens facility dropdown on work schedule
    And User selects "Çankaya" as work facility
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla oluşturuldu"




  Scenario: Mesai eklenmesi
    When User clicks Mesailer tab
    And User clicks Add New button
    When User clicks date picker icon
    And User selects appointment date "19 Tem 2030"
    And User opens end time dropdown on work schedule
    And User selects start time "20:00"
    And User opens end time dropdown on work schedule
    And User selects "23:00" as work end time
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"



  Scenario: İzin eklenmesi
    When User clicks Izinler tab
    And User clicks Add New button
    And User selects start time "09:00"
    And User opens end time dropdown on work schedule
    And User selects "15:00" as work end time
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"



  Scenario: Servis Ögeleri için Randevu Tipi ilişkilendirilmesi
    When User clicks Servis Ogeleri tab
    And User clicks Add New button
    When User opens Servis Ogesi dropdown
    And User selects "Sporcu Beslenmesi" as Hizmet Ogesi
    And User opens Randevu Tipi dropdown
    And User selects "Kontrol Muayenesi" as Sistem Turu
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"




  Scenario: Randevu sonrası not tanımının eklenmesi
    When User clicks Not tab
    And User clicks Add New button
    When User opens Not Tipi dropdown
    And User selects "Randevu Sonrası" as Not Tipi
    And User types "Randevu sonrası rapor verilecek" into note field
    And User clicks Save button on Definitions form
    Then User should see toast message "Başarıyla kaydedildi"


