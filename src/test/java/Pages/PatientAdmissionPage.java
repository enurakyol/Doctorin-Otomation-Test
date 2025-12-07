package Pages;

import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static Pages.CatalogPage.getWait;
import static Pages.LoginPage.getwait;
import static utility.BrowserDriver.driver;

public class PatientAdmissionPage {
    private static By hastaKabulMenu = By.xpath("//a[@href='admission-service/patient-search']");


    public static void clickHastaKabul() {
        driver.findElement(hastaKabulMenu).click();
    }

    private static By tanimlarMenu = By.id("MenuItem_AdmissionService");

    public static void clickTanimlarMenu() {
        driver.findElement(tanimlarMenu).click();

        try { Thread.sleep(500); } catch (Exception ignored) {}

        driver.navigate().refresh();
    }



    private static By systemTypeDropdown = By.xpath(
            "//label[contains(normalize-space(),'Sistem Türü')]" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );


    private static By systemTypeOption(String name) {
        return By.xpath(
                "//ul[@role='listbox' and contains(@class,'e-ul')]" +
                        "//li[@role='option' and normalize-space()='" + name + "']"
        );
    }


    public static void openSystemTypeDropdown() {
        driver.findElement(systemTypeDropdown).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }


    public static void selectSystemType(String name) {
        driver.findElement(systemTypeOption(name)).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }


    private static By etiketlerMenu = By.id("MenuItem_AdmissionService_Definitions_Tags");


    public static void clickEtiketlerMenu() {
        driver.findElement(etiketlerMenu).click();

        getWait().until(ExpectedConditions.urlContains("admission-service/tags"));

        driver.navigate().refresh();


    }

    private static By baslikInput = By.xpath(
            "//label[contains(normalize-space(),'Başlık')]" +
                    "/preceding-sibling::input"
    );

    public static void typeBaslik(String text) {

        driver.findElement(baslikInput).sendKeys(text);
    }


    private static By renkDropdown = By.xpath(
            "//label[contains(normalize-space(),'Renk')]" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );

    public static void openRenkDropdown() {
        driver.findElement(renkDropdown).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }


    private static By renkOption(String value) {
        return By.xpath(
                "//ul[@role='listbox' and contains(@class,'e-ul')]" +
                        "//li[@role='option' and @data-value='" + value + "']"
        );
    }

    public static void selectRenk(String value) {
       driver.findElement(renkOption(value)).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }


    private static By aciklamaInput = By.xpath(
            "//label[contains(normalize-space(),'Açıklama')]" +
                    "/ancestor::div[contains(@class,'e-input-group')][1]//input"
    );

    public static void typeAciklama(String text) {
        try { Thread.sleep(1500); } catch (Exception ignored) {}
        driver.findElement(aciklamaInput).sendKeys(text);
        try { Thread.sleep(1500); } catch (Exception ignored) {}
    }

    private static By baslikTextbox = By.id("Title");

    public static void typeBasliktextbox(String text) {
       driver.findElement(baslikTextbox).sendKeys(text);
        try { Thread.sleep(150); } catch (Exception ignored) {}
    }

    private static By autoServiceRuleMenu =
            By.id("MenuItem_AdmissionService_AutoServiceItemRule");

    public static void clickAutoServiceRuleMenu() {

       driver.findElement(autoServiceRuleMenu).click();

        try { Thread.sleep(300); } catch (Exception ignored) {}

        driver.navigate().refresh();
    }

    private static By hizmetOgesiDropdown = By.xpath(
            "//label[contains(normalize-space(),'Hizmet Öğesi')]" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );

    public static void openHizmetOgesiDropdown() {
       driver.findElement(hizmetOgesiDropdown).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}

    }

    private static By hizmetOgesiOption(String text) {
        return By.xpath(
                "//ul[@role='listbox' and contains(@class,'e-ul')]" +
                        "//li[@role='option' and normalize-space()='" + text + "']"
        );
    }

    public static void selectHizmetOgesi(String hizmetAdi) {
       driver.findElement(hizmetOgesiOption(hizmetAdi)).click();
        try { Thread.sleep(150); } catch (Exception ignored) {}
    }

    private static By departmanDropdown = By.xpath(
            "//label[normalize-space()='Departman']" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );

    public static void openDepartmanDropdown() {
        try { Thread.sleep(1500); } catch (Exception ignored) {}
       driver.findElement(departmanDropdown).click();
        try { Thread.sleep(1000); } catch (Exception ignored) {}
    }

    private static By departmanlarDropdown = By.xpath(
            "//label[normalize-space()='Departmanlar']" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );

    public static void openDepartmanlarDropdown() {
        try { Thread.sleep(1500); } catch (Exception ignored) {}
        driver.findElement(departmanlarDropdown).click();
        try { Thread.sleep(1000); } catch (Exception ignored) {}
    }

    private static By departmanOption(String text) {
        return By.xpath(
                "//ul[@role='listbox' and contains(@class,'e-ul')]" +
                        "//li[@role='option' and normalize-space()='" + text + "']"
        );
    }

    public static void selectDepartman(String name) {
        driver.findElement(departmanOption(name)).click();
        try { Thread.sleep(150); } catch (Exception ignored) {}

    }


    private static By doctorDropdown = By.xpath(
            "//label[contains(normalize-space(),'Doktor')]" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );


    public static void openDoctorDropdown() {
        driver.findElement(doctorDropdown).click();
    }


    private static By doctorOption(String text) {
        return By.xpath(
                "//ul[@role='listbox' and contains(@class,'e-ul')]" +
                        "//li[@role='option' and normalize-space()='" + text + "']"
        );
    }

    public static void selectDoctor(String doctorName) {
        driver.findElement(doctorOption(doctorName)).click();
        }


    private static By visitListMenu = By.id("MenuItem_AdmissionService_VisitList");


    public static void clickVisitListMenu() {
        driver.findElement(visitListMenu).click();

        try { Thread.sleep(800); } catch (Exception ignored) {}

        driver.navigate().refresh();


    }

    private static By visitSearchInput = By.id("search-input");

    public static void typeIntoVisitSearchBox(String text) {
        try { Thread.sleep(1500); } catch (Exception ignored) {}
        driver.findElement(visitSearchInput).click();
        try { Thread.sleep(1500); } catch (Exception ignored) {}
        driver.findElement(visitSearchInput).clear();
        try { Thread.sleep(1500); } catch (Exception ignored) {}
        driver.findElement(visitSearchInput).sendKeys(text);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    public static void pressEnterOnVisitSearchBox() {

        try { Thread.sleep(200); } catch (Exception ignored) {}
        driver.findElement(visitSearchInput).sendKeys(Keys.ENTER);
        try { Thread.sleep(5000); } catch (Exception ignored) {}
    }



    private static By visitDetailButton = By.xpath("//button[contains(normalize-space(), 'Detay')]");

    public static void clickVisitDetailButton() {

        driver.findElement(visitDetailButton).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }


    private static By patientserchmenu = By.id("MenuItem_AdmissionService_Definitions_PatientSearch");


    public static void clickPatientSearchMenu() {
        driver.findElement(patientserchmenu).click();

        try { Thread.sleep(800); } catch (Exception ignored) {}

        driver.navigate().refresh();


    }



    private static By etiketlerMultiInput = By.xpath(
            "//label[contains(normalize-space(),'Etiketler')]" +
                    "/following::div[contains(@class,'e-multiselect')][1]" +
                    "//input[contains(@class,'e-multiselect')]"
    );


    private static By etiketOption(String text) {
        return By.xpath(
                "//label[contains(normalize-space(),'Etiketler')]" +
                        "/following::ul[@role='listbox' and contains(@id,'multiselect')][1]" +
                        "//li[@role='option' and contains(normalize-space(),'" + text + "')]"
        );
    }


    public static void openEtiketlerMultiSelect() {
        driver.findElement(etiketlerMultiInput).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }


    public static void selectEtiket(String etiketAdi) {
        try { Thread.sleep(200); } catch (Exception ignored) {}
        driver.findElement(etiketOption(etiketAdi)).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }


    private static By kimlikInput = By.xpath(
            "//label[normalize-space()='Kimlik Numarası']" +
                    "/following::input[contains(@class,'e-maskedtextbox')][1]"
    );

    public static void typeKimlikNumarasi(String tckn) {
        driver.findElement(kimlikInput).sendKeys(tckn);

        driver.findElement(kimlikInput).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}


        driver.findElement(kimlikInput).sendKeys(Keys.HOME);
        try { Thread.sleep(100); } catch (Exception ignored) {}


        for (int i = 0; i < 20; i++) {
            driver.findElement(kimlikInput).sendKeys(Keys.DELETE);
        }


        driver.findElement(kimlikInput).sendKeys(Keys.HOME);
        driver.findElement(kimlikInput).sendKeys(tckn);

        try { Thread.sleep(300); } catch (Exception ignored) {}
    }



    private static By adInput = By.xpath(
            "//label[contains(normalize-space(),'Ad')]/following::input[1]"
    );


    private static By soyadInput = By.xpath(
            "//label[contains(normalize-space(),'Soyad')]/following::input[1]"
    );

    public static void typeAd(String ad) {

        try { Thread.sleep(500); } catch (Exception ignored) {}
        driver.findElement(adInput).sendKeys(ad);
        try { Thread.sleep(500); } catch (Exception ignored) {}
    }

    public static void typeSoyad(String soyad) {
       driver.findElement(soyadInput).sendKeys(soyad);
        try { Thread.sleep(500); } catch (Exception ignored) {}
    }

    private static By dogumTarihiInput = By.xpath(
            "//label[contains(normalize-space(),'Doğum Tarihi')]/following::input[1]"
    );

    public static void typeDogumTarihi(String date) {

     try { Thread.sleep(500); } catch (Exception ignored) {}

        driver.findElement(dogumTarihiInput).click();
        try { Thread.sleep(500); } catch (Exception ignored) {}
        driver.findElement(dogumTarihiInput).clear();
        try { Thread.sleep(500); } catch (Exception ignored) {}
        driver.findElement(dogumTarihiInput).sendKeys(date);
        try { Thread.sleep(500); } catch (Exception ignored) {}
        driver.findElement(dogumTarihiInput).sendKeys(Keys.TAB);
        try { Thread.sleep(500); } catch (Exception ignored) {}
    }


    private static By cepTelInput = By.xpath(
            "//label[contains(.,'Cep Telefonu')]" +
                    "/following::span[contains(@class,'col-span-4')][1]" +
                    "//input[@type='tel']"
    );


    public static void typeCepTelefonu(String phone) {
        try { Thread.sleep(500); } catch (Exception ignored) {}
        driver.findElement(cepTelInput).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
        driver.findElement(cepTelInput).sendKeys(phone);
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }




    private static By cinsiyetDropdown = By.xpath(
            "//label[contains(normalize-space(),'Cinsiyet')]" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );

    public static void openCinsiyetDropdown() {
        driver.findElement(cinsiyetDropdown).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }


    private static By cinsiyetOption(String text) {
        return By.xpath(
                "//ul[@role='listbox']//li[@role='option' and normalize-space()='" + text + "']"
        );
    }

    public static void selectCinsiyet(String gender) {
        driver.findElement(cinsiyetOption(gender)).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }


    private static By emailInput = By.xpath(
            "//label[contains(normalize-space(),'E-posta')]/following::input[1]"
    );

    public static void typeEmail(String email) {
        try { Thread.sleep(500); } catch (Exception ignored) {}
        driver.findElement(emailInput).clear();
        try { Thread.sleep(500); } catch (Exception ignored) {}
        driver.findElement(emailInput).sendKeys(email);
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }


    private static By patientDepartmanDropdown = By.xpath(
            "//label[normalize-space()='Departman']" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );



    private static By patientDepartmanOption(String name) {
        return By.xpath(
                "//ul[@role='listbox' and contains(@class,'e-list-parent')]" +
                        "//li[@role='option' and normalize-space()='" + name + "']"
        );
    }

    public static void openPatientDepartmanDropdown() {

            try { Thread.sleep(200); } catch (Exception ignored) {}
            driver.findElement(patientDepartmanDropdown).click();
            try { Thread.sleep(500); } catch (Exception ignored) {}
    }




    public static void selectPatientDepartman(String name) {

        try { Thread.sleep(200); } catch (Exception ignored) {}
        driver.findElement(patientDepartmanOption(name)).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }



    private static By patientDoctorDropdown = By.xpath(
            "//label[contains(normalize-space(),'Doktor')]" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );


    private static By patientDoctorOption(String name) {
        return By.xpath(
                "//ul[@role='listbox' and contains(@class,'e-list-parent')]" +
                        "//li[@role='option' and contains(normalize-space(),'" + name + "')]"
        );
    }


    public static void openPatientDoctorDropdown() {

        try { Thread.sleep(200); } catch (Exception ignored) {}
        driver.findElement(patientDoctorDropdown).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }


    public static void selectPatientDoctor(String doctorName) {

        try { Thread.sleep(150); } catch (Exception ignored) {}
        driver.findElement(patientDoctorOption(doctorName)).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }


    private static By saveButtonMain = By.xpath("//button[normalize-space()='Kaydet']");

    public static void clickSaveButtonMain() {

        try { Thread.sleep(120); } catch (Exception ignored) {}
        driver.findElement(saveButtonMain).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }

    private static By dogumTarihiValidation = By.xpath(
            "//div[contains(@class,'validation-message') and contains(.,'Doğum Tarihi')]"
    );

    public static void verifyDogumTarihiRequiredMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement msg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(dogumTarihiValidation)
        );

        Assert.assertEquals("Doğum Tarihi zorunludur", msg.getText().trim());
    }


    private static By geçersiztarihValidation = By.xpath(
            "//div[contains(@class,'validation-message') and contains(.,'Lütfen geçerli bir doğum tarihi girin')]"
    );

    public static void verifyGeçersizTarihiRequiredMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement msg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(geçersiztarihValidation)
        );

        Assert.assertEquals("Lütfen geçerli bir doğum tarihi girin", msg.getText().trim());
    }


    private static By toastByText(String text) {
        return By.xpath(
                "//div[contains(@class,'e-toast-content') and normalize-space()='" + text + "']"
        );
    }


    public static void verifyToastMessage(String expectedText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));

        WebElement toast = wait.until(
                ExpectedConditions.visibilityOfElementLocated(toastByText(expectedText))
        );

        Assert.assertEquals(expectedText, toast.getText().trim());
    }




}
