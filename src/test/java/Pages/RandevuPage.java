package Pages;

import org.openqa.selenium.By;


import static utility.BrowserDriver.driver;

public class RandevuPage {

    private static By appointmentButton = By.xpath(
            "//a[contains(@href,'appointment-service/appointments')]"
    );

    public static void clickAppointmentButton() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(appointmentButton).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }


    private static By tanimlarButton = By.xpath(
            "//a[@href='appointment-service/appointment-types']"
    );

    public static void clickTanimlarButton() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(tanimlarButton).click();
        try { Thread.sleep(500); } catch (Exception ignored) {}
        driver.navigate().refresh();
        try { Thread.sleep(700); } catch (Exception ignored) {}
    }



    private static By typeDropdown = By.xpath(
            "//label[normalize-space()='Tip']/following::span[contains(@class,'e-ddl')][1]"
    );

    public static void openTypeDropdown() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
       driver.findElement(typeDropdown).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }








    private static By rulesMenuButton = By.xpath(
            "//a[contains(@href,'appointment-service/appointment-rules') and normalize-space()='Kurallar']"
    );


    public static void clickRulesMenu() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(rulesMenuButton).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.navigate().refresh();
        try { Thread.sleep(700); } catch (Exception ignored) {}
    }





    private static By ruleTypeDropdown = By.xpath(
            "//label[normalize-space()='Randevu Kural Türü']" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );


    private static By ruleTypeOption(String text) {
        return By.xpath(
                "//ul[@role='listbox' and contains(@class,'e-list-parent')]" +
                        "//li[@role='option' and normalize-space()='" + text + "']"
        );
    }


    public static void openRuleTypeDropdown() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(ruleTypeDropdown).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }


    public static void selectRuleType(String text) {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(ruleTypeOption(text)).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }




    private static By ruleGenderDropdown = By.xpath(
            "//label[normalize-space()='Cinsiyet']" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );


    private static By ruleGenderOption(String text) {
        return By.xpath(
                "//ul[@role='listbox' and contains(@class,'e-list-parent')]" +
                        "//li[@role='option' and normalize-space()='" + text + "']"
        );
    }


    public static void openRuleGenderDropdown() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(ruleGenderDropdown).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }


    public static void selectRuleGender(String text) {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(ruleGenderOption(text)).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }



    private static By ruleDescriptionInput = By.xpath(
            "//label[normalize-space()='Açıklama']" +
                    "/following::span[contains(@class,'e-input-group')][1]//input"
    );

    public static void typeRuleDescription(String text) {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(ruleDescriptionInput).sendKeys(text);
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }



    private static By sourcesMenuButton = By.xpath(
            "//a[contains(@href,'appointment-service/appointment-resources') and normalize-space()='Kaynaklar']"
    );


    public static void clickResourcesMenu() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(sourcesMenuButton).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
        driver.navigate().refresh();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }



    private static By resourcesSearchInput = By.id("search-input");


    public static void typeIntoResourcesSearchBox(String text) {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(resourcesSearchInput).sendKeys(text);
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }


    private static By editButton = By.xpath(
            "//button[contains(@class,'e-Editbutton')]"
    );


    public static void clickEditButton() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(editButton).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }


    private static By editButtonkaynaklar = By.xpath(
            "//button[contains(@class,'e-Editbutton')]"
    );


    public static void clickEditButtonkaynaklar() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(editButtonkaynaklar).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }


    private static By Checkbox = By.xpath(
            "//div[normalize-space()='Kontrol Muayenesi']" +
                    "/ancestor::tr//input[contains(@class,'e-checkbox')]"
    );



    public static void clickCheckbox() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(Checkbox).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }


    private static By kontrolMuayenesiSpinUp = By.xpath(
            "//div[normalize-space()='Kontrol Muayenesi']" +
                    "/ancestor::tr//span[contains(@class,'e-numeric')]" +
                    "//span[contains(@class,'e-spin-up')]"
    );

    public static void clickKontrolMuayenesiArtikDegerSpinUp() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(kontrolMuayenesiSpinUp).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }

    private static By kontrolMuayenesiMultiSelectInput = By.xpath(
            "//div[normalize-space()='Kontrol Muayenesi']/ancestor::tr" +
                    "//input[contains(@class,'e-multiselect')]"
    );


    public static void openKontrolMuayenesiMultiSelect() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(kontrolMuayenesiMultiSelectInput).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }



    private static By multiSelectSelectAll = By.xpath(
            "//div[contains(@class,'e-selectall-parent')]"
    );

    public static void clickMultiSelectSelectAll() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(multiSelectSelectAll).click();
        try { Thread.sleep(250); } catch (Exception ignored) {}
    }

    private static By calismaTakvimi = By.xpath(
            "//div[contains(@class,'e-tab-wrap')]//div[normalize-space()='Çalışma Takvimi']"
    );

    public static void clickCalismaTakvimiTab() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(calismaTakvimi).click();
        try { Thread.sleep(250); } catch (Exception ignored) {}
    }

    private static By workCalendarCell = By.xpath("//td[@data-date='1628323200000']");

    public static void clickWorkCalendarCell() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(workCalendarCell).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }

    private static By endTimeIcon = By.xpath(
            "//label[normalize-space()='Bitiş Saati']" +
                    "/following::span[contains(@class,'e-time-icon')][1]"
    );


    private static By endTimeOption(String time) {
        return By.xpath(
                "//ul[@role='listbox']" +
                        "//li[@role='option' and normalize-space()='" + time + "']"
        );
    }

    public static void openEndTimeDropdown() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(endTimeIcon).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }

    public static void selectEndTime(String time) {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(endTimeOption(time)).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }

    private static By facilityDropdown = By.xpath(
            "//label[normalize-space()='Şube']" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );


    private static By facilityOption(String name) {
        return By.xpath(
                "//ul[@role='listbox']" +
                        "//li[@role='option' and normalize-space()='" + name + "']"
        );
    }

    public static void openFacilityDropdown() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(facilityDropdown).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }

    public static void selectFacility(String facilityName) {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(facilityOption(facilityName)).click();
        try { Thread.sleep(4000); } catch (Exception ignored) {}
    }


    private static By mesailerTab = By.xpath(
            "//div[contains(@class,'e-tab-text') and normalize-space()='Mesailer']" +
                    "/ancestor::div[contains(@class,'e-tab-wrap')][1]"
    );



    public static void clickMesailerTab() {

        try { Thread.sleep(4000); } catch (Exception ignored) {}
        driver.findElement(mesailerTab).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }



    private static By startTimeIcon = By.xpath(
            "//label[normalize-space()='Başlangıç Saati']" +
                    "/following::span[contains(@class,'e-time-icon')][1]"
    );


    private static By startTimeOption(String time) {
        return By.xpath(
                "//ul[@role='listbox']" +
                        "//li[@role='option' and normalize-space()='" + time + "']"
        );
    }


    public static void openStartTimeDropdown() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(startTimeIcon).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }


    public static void selectStartTime(String time) {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(startTimeOption(time)).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }


    private static By izinlerTab = By.xpath(
            "//div[contains(@class,'e-tab-text') and normalize-space()='İzinler']" +
                    "/ancestor::div[contains(@class,'e-tab-wrap')][1]"
    );

    public static void clickIzinlerTab() {
        try { Thread.sleep(4000); } catch (Exception ignored) {}
        driver.findElement(izinlerTab).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }


    private static By servisOgeleriTab = By.xpath(
            "//div[contains(@class,'e-tab-text') and normalize-space()='Servis Öğeleri']" +
                    "/ancestor::div[contains(@class,'e-tab-wrap')][1]"
    );

    public static void clickServisOgeleriTab() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(servisOgeleriTab).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }



    private static By servisOgesiDropdownIcon = By.xpath(
            "//label[normalize-space()='Servis Öğesi']" +
                    "/following::span[contains(@class,'e-ddl-icon')][1]"
    );



    public static void openServisOgesiDropdown() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(servisOgesiDropdownIcon).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }



    private static By randevuTipiDropdownIcon = By.xpath(
            "//label[normalize-space()='Randevu Tipi']" +
                    "/following::span[contains(@class,'e-ddl-icon')][1]"
    );


    public static void openRandevuTipiDropdown() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(randevuTipiDropdownIcon).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }

    private static By NotTab = By.xpath(
            "//div[contains(@class,'e-tab-text') and normalize-space()='Notlar']" +
                    "/ancestor::div[contains(@class,'e-tab-wrap')][1]"
    );


    public static void clickNotTab() {
        try { Thread.sleep(4000); } catch (Exception ignored) {}
        driver.findElement(NotTab).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }


    private static By noteTypeDropdownButton = By.xpath(
            "//label[normalize-space()='Not Tipi']" +
                    "/following::span[contains(@class,'e-ddl-icon')][1]"
    );

    private static By noteTypeOption(String text) {
        return By.xpath(
                "//ul[@role='listbox']//li[@role='option' and normalize-space()='" + text + "']"
        );
    }

    public static void openNoteTypeDropdown() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(noteTypeDropdownButton).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }

    public static void selectNoteType(String type) {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(noteTypeOption(type)).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }

    private static By noteInput = By.id("Note");

    public static void typeNote(String text) {
        try { Thread.sleep(350); } catch (Exception ignored) {}
        driver.findElement(noteInput).clear();
        try { Thread.sleep(350); } catch (Exception ignored) {}
        driver.findElement(noteInput).sendKeys(text);
        try { Thread.sleep(350); } catch (Exception ignored) {}
    }

    private static By reportsMenuButton =  By.xpath(
            "//a[@href='appointment-service/appointment-list']");

    public static void clickRaporlarMenu() {
        driver.findElement(reportsMenuButton).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.navigate().refresh();

        }




    private static By durumMultiInput = By.xpath(
            "//div[contains(@class,'e-multiselect')]" +
                    "//input[@placeholder='Durum' and contains(@class,'e-multiselect')]"
    );



    public static void openDurumMultiselect() {
        try { Thread.sleep(350); } catch (Exception ignored) {}
        driver.findElement(durumMultiInput).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }


    private static By statusOptionByName(String name) {
        return By.xpath(
                "//ul[contains(@id,'multiselect') and @role='listbox']" +
                        "//li[@role='option' and normalize-space()='" + name + "']"
        );
    }


    public static void clickStatusCheckbox(String name) {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(statusOptionByName(name)).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }



    private static By OzetRaporuButton = By.xpath(
            "//a[@href='appointment-service/appointment-summary-report']"
    );

    public static void clickOzetRaporuButton() {
        driver.findElement(OzetRaporuButton).click();
        try { Thread.sleep(500); } catch (Exception ignored) {}
        driver.navigate().refresh();
        try { Thread.sleep(700); } catch (Exception ignored) {}


    }


    private static By searchTextbox = By.xpath(
            "//input[@placeholder='Arama' and contains(@class,'e-textbox')]"
    );


    public static void typeSearchText(String text) {
        try { Thread.sleep(350); } catch (Exception ignored) {}
        driver.findElement(searchTextbox).clear();
        try { Thread.sleep(350); } catch (Exception ignored) {}
        driver.findElement(searchTextbox).sendKeys(text);
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }




}
