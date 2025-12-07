Feature: Finance kartı

  Background:
    Given User is on the login page
    And User logs in successfully
    When User clicks Hasta Kabul menu
    And User clicks patient search menu
    And User clicks filter icon
    And User clicks Clear button
    And User clicks Apply button
    And User types "TAHA ULU" into Visit search box
    And User presses Enter in Visit search box
    And User clicks Visit Detail button




  Scenario: Kullanıcı Hizmet Ekleme ve Template Kaydetme İşlemi Yapar, Kullanıcı Oluşturulan Template'i Uygular ve Hizmeti İptal Eder
    When User clicks the add button in Service List section
    When User types "EKG" into Service Search box
    And User selects "EKG" service from the list
    And User types "3" into Service Quantity box
    When User types "antijen" into Service Search box
    And User selects "antijen" service from the list
    And User deletes "antijen" service
    When User types "spor" into Service Search box
    And User selects "Sporcu Beslenmesi" service from the list
    And User clicks Save Template button
    And User types "Resmi" into Title box
    And User clicks Save Template in modal
    And User clicks Templates tab
    When User types "Resmi" into Template Search box
    And User selects "Resmi" Template from the list
    And User clicks Save button on Definitions form
    And User clicks three dots on "Sporcu Beslenmesi" service
    And User cancels service item
    And User clicks Yes button


  Scenario: Kullanıcı Tedavi Planı Ekler
    When User clicks Therapy Plan add icon
    When User types "parol" into Treatment Package search box
    And User selects "parol" treatment package from list
    And User clicks Save button on Definitions form
    When User clicks Create Invoice button
    Then User should see toast message "Fatura başarıyla oluşturuldu."


  Scenario: Kullanıcı Fatura ve Taksit İşlemlerini Yapar
    When User clicks indirm add icon
    When User types "4" into Installment input
    And User clicks Save button on Definitions form
    And User clicks Save button on Definitions form


  Scenario: Kullanıcı Avans Ekleme İşlemleri Yapar
    When User clicks Advance add icon
    And User enters "100" into Amount input
    And User clicks Save button on Definitions form

    When User clicks Advance add icon
    When User clicks Credit Card tab
    And User enters "100" into Amount input
    And User clicks Save button on Definitions form

    When User clicks Advance add icon
    And User clicks transfer tab
    And User enters "100" into Amount input
    When User selects "USD" from currency dropdown
    And User clicks Save button on Definitions form
    Then User should see toast message "Avans başarıyla eklendi."


  Scenario: Kullanıcı Avans Silme, Düzenleme ve İade İşlemleri Yapar
    And User clicks Advance
    When User clicks three dots on "100,00 ₺" balance
    When User clicks cancel option
    And User clicks Yes button
    When User clicks three dots on "100,00 $" balance
    And User clicks edit option
    And User enters "50" into Amount input
    And User clicks Save button on Definitions form
    When User clicks three dots on "100,00 ₺" balance
    And User clicks return option
    And User clicks Save button on Definitions form
    Then User should see toast message "İade işlemi başarıyla tamamlandı."


  Scenario: Kullanıcı Tahsilat İşlemleri Yapar
    When User clicks invoice three dots
    And User clicks Payment Receive option
    When User clicks Credit Card tab
    When User clicks plus add icon
    And User clicks Payment Receive button two
    When User clicks Invoice Payment add icon
    When User clicks Avans tab
    When User clicks plus add icon
    When User clicks Credit Card tab
    When User enters amount "1000"
    When User clicks plus add icon
    When User clicks Cash tab
    And User enters amount "1000"
    When User clicks plus add icon
    And User clicks transfer tab
    When User clicks plus add icon
    And User clicks Create Invoice button
    Then User should see toast message "Fatura başarıyla oluşturuldu."


  Scenario: Kullanıcı Medipol Sekmesinden Fatura Oluşturur
    When User clicks Medipol tab
    When User clicks Invoice add icon
    And User clicks transfer tab
    When User clicks plus add icon
    And User clicks Create Invoice button
    Then User should see toast message "Fatura başarıyla oluşturuldu."


  Scenario: Kullanıcı Randevu Oluşturur ve Hasta Notu Ekler
    When User clicks Randevu
    When User clicks date picker icon
    And User selects appointment date "25 Tem 2026"
    And User selects start time "14:00"
    And User clicks Save button on Definitions form
    When User expands patient note section
    And User types "deneme" into patient note
    And User clicks Save button on Definitions form
    And User clicks Hasta Notu close button


  Scenario: Hasta Kabul
    When User clicks bag icon button
    And User opens Departman dropdown
    And User selects "KBB" as Departman
    And User opens patient Doctor dropdown
    And User selects doctor "Uzm. Dr. Aykan BÜYÜKAYDIN"
    And User clicks Save button on Definitions form
