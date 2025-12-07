package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;


import static utility.BrowserDriver.driver;

public class FinanceCardPage {
    private static By addServiceButton = By.xpath(
            "//label[normalize-space()='Hizmet Listesi']" +
                    "/following::button[contains(@class,'e-icon-btn')][1]"
    );


    public static void clickAddServiceButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(addServiceButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By serviceSearchInput = By.xpath(
            "//input[@data-testid='admission-procedure-search' and @placeholder='Hizmet Arama']"
    );

    public static void typeServiceSearch(String text) {
        driver.findElement(serviceSearchInput).click();
        driver.findElement(serviceSearchInput).clear();
        driver.findElement(serviceSearchInput).sendKeys(text);
    }

    private static By serviceOption(String text) {
        return By.xpath(
                "//p[starts-with(@data-testid,'procedure-name')" +
                        " and normalize-space()='" + text + "']" +
                        "/ancestor::div[@data-testid]"
        );
    }

    public static void selectService(String serviceName) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(serviceOption(serviceName)).click();
    }

    private static By numericInput = By.xpath(
            "//input[contains(@class,'e-numerictextbox') and @role='spinbutton']"
    );


    public static void typeNumericValue(String value) {
        driver.findElement(numericInput).clear();
        try { Thread.sleep(200); } catch (Exception ignored) {}
       driver.findElement(numericInput).sendKeys(value);
    }

    private static By deleteServiceButton(String serviceName) {
        return By.xpath(
                "//tr[.//p[normalize-space()='" + serviceName + "']]" +
                        "//button[.//span[contains(@class,'e-trash')]]"
        );
    }

    public static void deleteService(String serviceName) {
        try { Thread.sleep(200); } catch (Exception ignored) {}
        driver.findElement(deleteServiceButton(serviceName)).click();
    }



    private static By saveTemplateButton = By.xpath(
            "//button[normalize-space()='Şablonu Kaydet']"
    );

    public static void clickSaveTemplateButton() {
        driver.findElement(saveTemplateButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By titleInput = By.xpath(
            "//label[contains(normalize-space(),'Başlık')]/following::input[1]"
    );


    public static void typeTitle(String text) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(titleInput).sendKeys(text);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By saveTemplateModalButton = By.xpath(
            "//form[@id='prescription-template-form']//button[normalize-space()='Kaydet']");

    public static void clickSaveTemplateModalButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(saveTemplateModalButton).click();
    }


    private static By templatesTab = By.xpath(
            "//label[normalize-space()='Şablonlar']"
    );

    public static void clickTemplatesTab() {
       driver.findElement(templatesTab).click();
    }

    private static By templateSearchInput = By.xpath(
            "//input[@data-testid='admission-template-search' and @placeholder='Şablon Arama']"
    );

    public static void typeTemplateSearch(String text) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(templateSearchInput).click();
        driver.findElement(templateSearchInput).clear();
        driver.findElement(templateSearchInput).sendKeys(text);
        driver.findElement(templateSearchInput).sendKeys(Keys.ENTER);
    }

    private static By templateOption(String text) {
        return By.xpath(
                "//p[starts-with(@data-testid,'template-title')" +
                        " and normalize-space()='" + text + "']" +
                        "/ancestor::div[@data-testid and starts-with(@data-testid,'template-item')]"
        );
    }

    public static void selectTemplate(String templateName) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(templateOption(templateName)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By cancelServiceMenuItem = By.xpath(
            "//li[@role='menuitem' and normalize-space()='Servis Öğesini İptal Et']"
    );


    public static void clickCancelServiceMenuItem() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(cancelServiceMenuItem).click();
    }

    private static By therapyPlanAddButton = By.xpath(
            "//p[starts-with(normalize-space(),'Tedavi Planları (')]" +
                    "/parent::div/following-sibling::div//button[.//span[contains(@class,'hio-plus')]]"
    );


    public static void clickTherapyPlanAddButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(therapyPlanAddButton).click();
    }

    private static By serviceThreeDots(String serviceName) {
        return By.xpath(
                "//tr[.//p[normalize-space()='" + serviceName + "']]"
                        + "//button[contains(@class,'e-dropdown-btn')]"
        );
    }


    public static void clickServiceThreeDots(String serviceName) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(serviceThreeDots(serviceName)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }



    private static By treatmentPackageSearchInput = By.xpath(
            "//div[contains(@class,'search-dropdown-wrapper')]//input[@placeholder='Tedavi Paketi Ara']"
    );

    public static void typeTreatmentPackageSearch(String text) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(treatmentPackageSearchInput).click();
        driver.findElement(treatmentPackageSearchInput).clear();
        driver.findElement(treatmentPackageSearchInput).sendKeys(text);

    }



    private static By treatmentPackageOption(String text) {
        return By.xpath(
                "//p[@title and normalize-space()='" + text + "']" +
                        "/ancestor::div[contains(@class,'cursor-pointer')]"
        );
    }


    public static void selectTreatmentPackage(String packageName) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(treatmentPackageOption(packageName)).click();
        try { Thread.sleep(800); } catch (Exception ignored) {}
    }


    private static By indirimAddButton = By.xpath(
            "//p[starts-with(normalize-space(),'İndirim (')]" +
                    "/parent::div/following-sibling::div//button[.//span[contains(@class,'hio-plus')]]"
    );


    public static void clickindirimButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(indirimAddButton).click();
    }


    private static By createInvoiceButton = By.xpath("//button[normalize-space()='Fatura Oluştur']");


    public static void clickCreateInvoiceButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(createInvoiceButton).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }

    private static By installmentInput = By.xpath(
            "//input[contains(@class,'e-numerictextbox') and @role='spinbutton']"
    );

    public static void typeInstallmentValue(String value) {
        driver.findElement(installmentInput).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(installmentInput).sendKeys(value);
        try { Thread.sleep(200); } catch (Exception ignored) {}
        driver.findElement(installmentInput).sendKeys(Keys.ENTER);


    }
    private static By advanceAddButton = By.xpath(
            "//p[starts-with(normalize-space(),'Avans (')]" +
                    "/parent::div/following-sibling::div//button[.//span[contains(@class,'hio-plus')]]"
    );


    public static void clickadvanceButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(advanceAddButton).click();
    }


    private static By amountInput = By.xpath(
            "//label[normalize-space()='Tutar']/following::input[contains(@class,'e-numerictextbox') and @role='spinbutton'][1]"
    );

    public static void typeAmount(String amount) {

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(amountInput).click();
        driver.findElement(amountInput).clear();
        driver.findElement(amountInput).sendKeys(amount);
        driver.findElement(amountInput).sendKeys(Keys.TAB);
    }

    private static By creditCardTab = By.xpath(
            "//div[@class='e-tab-text' and normalize-space()='Kredi Kartı']"
    );

    public static void clickCreditCardTab() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(creditCardTab).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By transferTab = By.xpath(
            "//div[@class='e-tab-text' and normalize-space()='Havale']"
    );

    public static void clicktransferTab() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(transferTab).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }



    private static By currencyDropdown = By.xpath(
            "//span[contains(@class,'e-ddl') and contains(@class,'e-input-group')]"
    );


    private static By currencyOption(String currency) {
        return By.xpath(
                "//li[contains(@class,'e-list-item') and normalize-space()='" + currency + "']"
        );
    }

    public static void selectCurrency(String currency) {

        driver.findElement(currencyDropdown).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(currencyOption(currency)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By advance = By.xpath(
            "//p[starts-with(normalize-space(),'Avans (')]"
    );


    public static void clickadvance() {
        driver.findElement(advance).click();
    }


    private static By paymentThreeDots(String balanceText) {
        return By.xpath(
                "//div[contains(@class,'flex items-center justify-between')]" +
                        "[.//div[contains(@class,'w-fit inline-flex')]" +
                        "[contains(normalize-space(), 'Bakiye: " + balanceText + "')]]" +
                        "//button[contains(@class,'e-dropdown-btn')]"
        );
    }

    public static void clickPaymentThreeDots(String balanceText) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(paymentThreeDots(balanceText)).click();
    }

    private static By cancelOption = By.xpath(
            "//li[@role='menuitem' and normalize-space()='İptal Et']"
    );

    public static void clickCancelOption() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(cancelOption).click();
    }

    private static By editOption = By.xpath(
            "//li[@role='menuitem' and normalize-space()='Düzenle']"
    );

    public static void clickEditOption() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(editOption).click();
    }

    private static By returnOption = By.xpath(
            "//li[@role='menuitem' and normalize-space()='İade']"
    );

    public static void clickReturnOption() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(returnOption).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By PaymentAddButton = By.xpath(
            "//p[contains(normalize-space(),'Fatura ve Ödeme')]/ancestor::div[contains(@class,'flex')][1]"
                    + "//button[.//span[contains(@class,'hio-plus')]]"
    );

    public static void clickPaymentAddButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(PaymentAddButton).click();
    }

    private static By globalAddButton = By.xpath(
            "//button[@type='submit' and .//span[contains(@class,'e-plus')]]"
    );

    public static void clickGlobalAddButton() {
        driver.findElement(globalAddButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By avansTab = By.xpath(
            "//div[@role='tab' and .//div[contains(@class,'e-tab-text')]//div[normalize-space()='Avans']]"
    );

    public static void clickAvansTab() {
        driver.findElement(avansTab).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }



    private static By numInput = By.xpath(
            "//div[contains(@class,'col-span-1') and .//p[normalize-space()='Tutar']]" +
                    "//input[contains(@class,'e-numerictextbox') and @role='spinbutton']"
    );



    public static void typenumeric(String numericText) {
        driver.findElement(numInput).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(numInput).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(numInput).sendKeys(numericText);
       try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By randevularAddButton = By.xpath(
            "//p[normalize-space()='Randevular']" +
                    "/ancestor::div[contains(@class,'w-full')]" +
                    "//button[.//span[contains(@class,'hio-plus')]]"
    );


    public static void clickrandevuButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(randevularAddButton).click();
    }

    private static By cashTab = By.xpath(
            "//div[contains(@class,'e-tab-text')]//div[contains(@class,'flex') and contains(normalize-space(),'Nakit')]"
    );

    public static void clickCashTab() {
        driver.findElement(cashTab).click();
    }

    private static By medipolTab = By.xpath(
            "//div[@role='tab']//div[contains(@class,'e-tab-text') and normalize-space()='MEDİPOL']"
    );

    public static void clickMedipolTab() {
        try { Thread.sleep(200); } catch (Exception ignored) {}
       driver.findElement(medipolTab).click();
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }



    private static By invoiceAddButton = By.xpath(
            "//div[contains(@class,'bg-slate-100')]" +
                    "[.//p[normalize-space()='Fatura']]" +
                    "//button[.//span[contains(@class,'hio-plus')]]"
    );


    public static void clickInvoiceAdd() {

        driver.findElement(invoiceAddButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By tabRightArrow(String tabName) {
        return By.xpath(
                "//div[contains(@class,'e-toolbar-item') and @aria-selected='true']" +
                        "//div[contains(@class,'e-tab-text') and normalize-space()='" + tabName + "']" +
                        "/ancestor::div[contains(@class,'bg-white') or contains(@class,'rounded-xl')]" +
                        "//button[.//span[contains(@class,'hio-arrow-rtl')]]"
        );
    }

    public static void clickTabRightArrow(String tabName) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(tabRightArrow(tabName)).click();

    }


    private static By kurumTab = By.xpath(
            "//div[contains(@class,'e-tab-text') and normalize-space()='Kurum']"
    );

    public static void clickKurumTab() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(kurumTab).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }
    private static By hastaNotuCloseButton = By.xpath(
            "//div[contains(@class,'flex') and contains(@class,'justify-between')" +
                    " and .//h2[normalize-space()='Hasta Notu']]" +
                    "//button"
    );


    public static void clickHastaNotuClose() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(hastaNotuCloseButton).click();
    }


    private static By CloseButton = By.xpath(
            "//span[contains(@class,'e-close-icon') or @title='Kapat']"
    );

    public static void clickCloseButton() {

       driver.findElement(CloseButton).click();
    }



    private static By dateInput = By.xpath(
            "//label[normalize-space()='Tarih']/following::input[contains(@class,'e-datepicker')][1]"
    );

    private static By closeIcon = By.xpath("//span[@role='button' and @aria-label='close']");


    public static void typeAppointmentDate(String date) {
       try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(dateInput).click();
        driver.findElement(closeIcon).click();
        driver.findElement(dateInput).sendKeys(date);
    }



    private static By hastaNotuToggleButton = By.xpath(
            "//p[contains(normalize-space(),'Hasta Notu')]" +
                    "/ancestor::div[contains(@class,'w-full')][1]" +
                    "//button[.//span[contains(@class,'hio-arrow-rtl')]]"
    );


    private static By patientNoteTextarea = By.xpath(
            "//textarea[@placeholder='Yeni bir hasta notu yazın...']"
    );



    public static void clickHastaNotuToggle() {
       try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(hastaNotuToggleButton).click();

    }

    public static void typePatientNote(String note) {
       try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(patientNoteTextarea).click();
        driver.findElement(patientNoteTextarea).clear();
        driver.findElement(patientNoteTextarea).sendKeys(note);
    }



    private static By bagButton = By.xpath(
            "//div[starts-with(@id,'tooltip-') and contains(@class,'e-tooltip')]" +
                    "//button[contains(@class,'e-soft-button')]"
    );


    public static void clickBagButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(bagButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By paymentReceiveButton = By.xpath("//li[@role='menuitem' and normalize-space()='Ödeme Al']");

    public static void clickPaymentReceive() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(paymentReceiveButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By paymentReceiveButtontwo = By.xpath("//button[normalize-space()='Ödeme Al']");

    public static void clickPaymentReceivetwo() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(paymentReceiveButtontwo).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }



    private static By firstInvoiceCard = By.xpath(
            "(//div[contains(@class,'rounded-xl') and contains(@class,'border')])[1]"
    );


    private static By firstInvoiceThreeDots = By.xpath(
            "(//div[contains(@class,'rounded-xl') and contains(@class,'border')])[1]" +
                    "//button[contains(@class,'e-dropdown-btn') and contains(@class,'e-icon-btn')]"
    );


    public static void clickInvoiceThreeDots() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}

        Actions actions = new Actions(driver);

        actions.moveToElement(
                driver.findElement(firstInvoiceCard)
        ).perform();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(firstInvoiceThreeDots).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    private static By datePickerIcon = By.xpath(
            "//span[contains(@class,'e-date-icon') and contains(@class,'e-icons')]"
    );


    public static void clickDatePickerIcon() {
        try { Thread.sleep(5000); } catch (Exception ignored) {}
        driver.findElement(datePickerIcon).click();
        try { Thread.sleep(5000); } catch (Exception ignored) {}


    }


}
