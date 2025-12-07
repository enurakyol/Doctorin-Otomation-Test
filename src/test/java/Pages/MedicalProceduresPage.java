package Pages;

import org.openqa.selenium.By;

import utility.BrowserDriver;





public class MedicalProceduresPage extends BrowserDriver {

    private static By definitionsMenu =
            By.id("MenuItem_TreatmentService");

    public static void clickDefinitionsMenu() {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(definitionsMenu).click();
        try {Thread.sleep(3000);} catch (Exception ignored) {}
    }

    public static boolean isOnMedicalProceduresPage() {
        return driver.getCurrentUrl().contains("treatment-service/work-list");
    }

    public static boolean isOnDefinitionsPage() {
        return driver.getCurrentUrl().contains("treatment-service/custom-drugs");
    }

    public static boolean isOnExaminationPage() {
        return driver.getCurrentUrl().contains("treatment-service/examination-requirements");
    }


    private static By prescriptionTypeDropdown =
            By.xpath("//label[normalize-space()='Reçete Türü']/following::span[contains(@class,'e-ddl')][1]");

    private static By addNewButton = By.xpath("//button[normalize-space()='Yeni Ekle']");

    private static By nameInput =
            By.xpath("//label[normalize-space()='Ad']/following::input[@type='text'][1]");

    private static By barcodeInput =
            By.xpath("//label[normalize-space()='Barkod']/following::input[@type='text'][1]");

    private static By prescriptionTypeOption(String type) {
        return By.xpath("//li[normalize-space()='" + type + "']");
    }

    private static By saveButton =
            By.xpath("//button[normalize-space()='Kaydet']");

    private static By nameFilterTextBox =
            By.cssSelector("input[placeholder='Ara']");

    private static By searchIcon = By.xpath("//span[contains(@class,'e-search')]");

    private static By editButton = By.xpath("//li[normalize-space()='Düzenle']");

    private static By editNameInput =
            By.xpath("//label[normalize-space()='Ad']/following::input[@type='text'][1]");

    private static By deactivateButton =
            By.xpath("//span[contains(@class,'hio-x-circle')]/parent::li");

    private static By actionMenuButton(String name) {
        return By.xpath("//td[normalize-space()='" + name + "']/following::span[contains(@class,'e-caret')][1]");
    }

    private static By save2Button =
            By.xpath("//button[normalize-space()='Kaydet']");

    private static By YesButton =
            By.xpath("//button[normalize-space()='Evet']");

    private static By filterIcon = By.xpath("//span[contains(@class,'e-filter')]");


    private static By statusDropdown =
            By.xpath("//label[normalize-space()='Durum']/following::input[contains(@class,'e-dropdownlist')][1]");


    private static By statusOption(String text) {
        return By.xpath("//li[normalize-space()='" + text + "']");
    }

    private static By applyButton = By.xpath("//button[normalize-space()='Uygula']");

    private static By examinationButton = By.xpath("//a[@id='MenuItem_TreatmentService_ExaminationRequirement']");

    private static By actionexaminationMenuButton(String name) {
        return By.xpath(
                "//tr[.//td[contains(normalize-space(),'" + name + "')]]" +
                        "//span[contains(@class,'e-caret')]"
        );
    }




    public static void clickAddNewButton() {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(addNewButton).click();
        try {Thread.sleep(3000);} catch (Exception ignored) {}
    }

    public static void typeName(String name) {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(nameInput).sendKeys(name);
        try {Thread.sleep(3000);} catch (Exception ignored) {}
    }

    public static void typeBarcode(String barcode) {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(barcodeInput).sendKeys(barcode);
        try {Thread.sleep(3000);} catch (Exception ignored) {}

    }
    public static void selectPrescriptionType(String type) {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(prescriptionTypeDropdown).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(By.xpath("//li[normalize-space()='" + type + "']")).click();
    }

    public static void clickSaveButtonOnDefinitionsForm() {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(saveButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void typeNameInFilter(String value) {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(nameFilterTextBox).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(nameFilterTextBox).clear();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(nameFilterTextBox).sendKeys(value);
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void clickSearchIcon() {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(searchIcon).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void openActionMenuFor(String name) {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(actionMenuButton(name)).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void clickEditButton() {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(editButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void clearAndTypeName(String newName) {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(editNameInput).clear();
        try { Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(editNameInput).sendKeys(newName);
        try { Thread.sleep(3000);} catch (Exception ignored) {}
    }

    public static void clickSaveButtonOnEditForm() {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(save2Button).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void clickDeactivate() {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(deactivateButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void clickYes() {
        try {Thread.sleep(3000);} catch (Exception ignored) {}
        driver.findElement(YesButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void clickFilterIcon() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(filterIcon).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void selectStatusFilter(String status) {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(statusDropdown).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(statusOption(status)).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void clickApplyButton() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(applyButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void clickExaminationButton() {

        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(examinationButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    private static By departmentDropdown = By.xpath(
            "//label[normalize-space()='Departmanlar']" +
                    "/following::div[contains(@class,'e-multi-select-wrapper')][1]"
    );


    public static void clickDepartmentDropdown() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(departmentDropdown).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}

    }

    private static By departmanOption(String department) {
        return By.xpath(".//li[normalize-space()='" + department + "']");
    }


    public static void selectDepartmentOption(String department) {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(departmanOption(department)).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void openExaminationActionMenuFor(String name) {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(actionexaminationMenuButton(name)).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    private static By deleteButton =
            By.xpath("//li[normalize-space()='Sil' or .//span[contains(@class,'e-trash')]]");


    public static void clickDelete() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
     driver.findElement(deleteButton).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }

    private static By dateRangeIcon = By.xpath(
            "//span[contains(@class,'e-range-icon')]"
    );

    private static By datePresetOption(String name) {
        return By.xpath(
                "//div[contains(@class,'e-daterangepicker')]//li[@role='option' and normalize-space()='" + name + "']"
        );
    }

    public static void openDateRangePicker() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(dateRangeIcon).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    public static void selectDatePreset(String presetName) {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(datePresetOption(presetName)).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    private static By clearButton = By.xpath("//button[normalize-space()='Temizle']");

    public static void clickClearButton() {
        driver.findElement(clearButton).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }


    private static By doctorsDropdown = By.xpath(
            "//label[normalize-space()='Doktorlar']" +
                    "/following-sibling::div//div[contains(@class,'e-multi-select-wrapper')]"
    );

    private static By doctorOption(String name) {
        return By.xpath("//li[@role='option' and normalize-space()='" + name + "']");
    }



    public static void openDoctorsDropdown() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(doctorsDropdown).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    public static void selectDoctor(String name) {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(doctorOption(name)).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    private static By detailButton = By.xpath("//button[@data-testid='work-list-detail-0']");

    public static void clickDetailButton() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(detailButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


}
