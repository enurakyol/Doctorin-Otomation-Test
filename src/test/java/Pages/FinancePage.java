package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static Pages.CatalogPage.getWait;
import static utility.BrowserDriver.driver;

public class FinancePage {


    private static By financeBox = By.xpath(
            "//a[.//p[normalize-space()='Finans']]"
    );

    public static void clickFinanceBox() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(financeBox).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By accountDropdown = By.xpath(
            "//label[normalize-space()='Hesap']/following::span[contains(@class,'e-ddl')][1]"
    );


    public static void clickaccountDropdown() {
        driver.findElement(accountDropdown).click();
    }


    private static By accountHospital(String name) {
        return By.xpath(
                "//li[@role='option' and contains(@class,'e-list-item') and normalize-space()='" + name + "']"
        );
    }

    public static void selectHospital(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(accountHospital(name)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By hesaplarMenu = By.cssSelector("a[href='finance-service/accounts']");


    public static void clickHesaplarMenu() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(hesaplarMenu).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.navigate().refresh();
    }


    private static By commercialTypeDropdown = By.xpath(
            "//label[normalize-space()='Ticari Türü']/following::span[contains(@class,'e-ddl')][1]"
    );

    public static void clickCommercialTypeDropdown() {
        driver.findElement(commercialTypeDropdown).click();
    }


    private static By commercialTypeOption(String name) {
        return By.xpath(
                "//li[@role='option' and contains(@class,'e-list-item') and normalize-space()='" + name + "']"
        );
    }

    public static void selectCommercialType(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(commercialTypeOption(name)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By taxNumberInput = By.xpath(
            "//label[normalize-space()='Vergi Numarası']/following::input[1]"
    );

    public static void typeTaxNumber(String number) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(taxNumberInput).sendKeys(number);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By taxOfficeInput = By.xpath(
            "//label[normalize-space()='Vergi Dairesi']/following::input[1]"
    );

    public static void typeTaxOffice(String office) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(taxOfficeInput).sendKeys(office);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By urnInput = By.xpath(
            "//label[normalize-space()='Urn']/following::input[1]"
    );

    public static void typeUrn(String urn) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(urnInput).sendKeys(urn);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By invoiceScenarioDropdown = By.xpath(
            "//label[normalize-space()='E-Fatura Senaryosu']/following::span[contains(@class,'e-ddl')][1]"
    );

    public static void openInvoiceScenarioDropdown() {
       driver.findElement(invoiceScenarioDropdown).click();
    }

    private static By invoiceScenarioOption(String name) {
        return By.xpath(
                "//li[@role='option' and normalize-space()='" + name + "']"
        );
    }

    public static void selectInvoiceScenario(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(invoiceScenarioOption(name)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By addressAccordion = By.xpath(
            "//div[contains(@class,'e-acrdn-header-content') and normalize-space()='Adres']"
    );

    public static void clickAddressAccordion() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(addressAccordion).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By countryDropdown = By.xpath(
            "//label[normalize-space()='Ülke']/following::span[contains(@class,'e-ddl')][1]"
    );

    public static void clickCountryDropdown() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(countryDropdown).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By countryFilterInput = By.xpath("//input[contains(@class,'e-input-filter')]");

    public static void typeCountryFilter(String text) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(countryFilterInput).sendKeys(text);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By countryOption(String name) {
        return By.xpath("//li[@role='option' and normalize-space()='" + name + "']");
    }

    public static void selectCountry(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(countryOption(name)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }



    private static By customCurrencyMenu = By.cssSelector("a[href='finance-service/custom-currency-rates']");

    public static void clickCustomCurrencyMenu() {
        driver.findElement(customCurrencyMenu).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.navigate().refresh();
    }


    private static By targetCurrencyDropdown = By.xpath(
            "//label[normalize-space()='Hedef Para Birimi']/following::span[contains(@class,'e-ddl')][1]"
    );

    public static void clickTargetCurrencyDropdown() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(targetCurrencyDropdown).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By targetCurrencyOption(String name) {
        return By.xpath("//li[@role='option' and normalize-space()='" + name + "']");
    }

    public static void selectTargetCurrency(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(targetCurrencyOption(name)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By currencyRateInput = By.xpath(
            "//label[normalize-space()='Döviz Kuru']/following::input[contains(@class,'e-numerictextbox')][1]"
    );

    public static void typeCurrencyRate(String value) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(currencyRateInput).sendKeys(value);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By sourceCurrencyDropdown = By.xpath(
            "//label[normalize-space()='Kaynak Para Birimi']/following::span[contains(@class,'e-ddl')][1]"
    );


    private static By sourceCurrencyOption(String name) {
        return By.xpath("//li[@role='option' and normalize-space()='" + name + "']");
    }


    public static void selectSourceCurrency(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(sourceCurrencyDropdown).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(sourceCurrencyOption(name)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By posDevicesMenu = By.cssSelector("a[href='finance-service/pos-devices']");

    public static void clickPosDevicesMenu() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(posDevicesMenu).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.navigate().refresh();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By codeInput = By.xpath(
            "//label[normalize-space()='Kod']/following::input[@type='text'][1]"
    );

    public static void typeCode(String code) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(codeInput).sendKeys(code);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By nameInput = By.xpath(
            "//label[normalize-space()='Ad']/following::input[@type='text'][1]"
    );

    public static void typeName(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(nameInput).sendKeys(name);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By nameInputEdit = By.xpath(

            "//label[normalize-space()='Ad']/following::input[@type='text'][1]"
    );

    public static void editName(String newName) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(nameInputEdit).clear();
        try { Thread.sleep(200); } catch (Exception ignored) {}
        driver.findElement(nameInputEdit).sendKeys(newName);
    }

    private static By subeHesaplariMenu = By.cssSelector("a[href='finance-service/facility-accounts']");

    public static void clickSubeHesaplariMenu() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(subeHesaplariMenu).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.navigate().refresh();
    }


    private static By raporlarMenu = By.cssSelector("a[href='finance-service/invoice-report']");

    public static void clickRaporlarMenu() {
        driver.findElement(raporlarMenu).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.navigate().refresh();
    }



    private static By invoiceNoInput = By.xpath(
            "//label[normalize-space()='Fatura No']" +
                    "/following::input[contains(@class,'e-textbox')][1]"
    );

    public static void typeInvoiceNo(String invoiceNo) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(invoiceNoInput).sendKeys(invoiceNo);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By recordActionDropdown = By.xpath(
            "//button[contains(@class,'e-dropdown-btn') and contains(@class,'table-action-cell')]"
    );

    public static void openRecordActionMenu() {
      try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(recordActionDropdown).click();
      try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By detayliGoruntuleOption = By.xpath(
            "//ul[contains(@class,'e-dropdown-menu')]//li[normalize-space()='Detaylı Görüntüle']"
    );

    public static void clickDetayliGoruntule() {

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(detayliGoruntuleOption).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By odemeListesiMenu = By.id("MenuItem_FinanceService_PaymentReport");

    public static void openOdemeListesiMenu() {
        driver.findElement(odemeListesiMenu).click();
        try { Thread.sleep(600); } catch (Exception ignored) {}
        driver.navigate().refresh();
    }


}
