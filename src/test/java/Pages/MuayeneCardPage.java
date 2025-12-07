package Pages;

import org.openqa.selenium.By;

import org.openqa.selenium.Keys;


import static utility.BrowserDriver.driver;

public class MuayeneCardPage {

    static By muayeneLink = By.xpath("//a[normalize-space()='Muayene']");

    public static void clickMuayene() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(muayeneLink).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By addButton = By.xpath("//i[contains(@class,'hgs-editor-post-add')]/ancestor::button");
    private static By muayeneFormButton = By.xpath("//button[normalize-space()='Muayene Formu']");


    public static void addButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(addButton).click();
    }

    public static void clickMuayeneForm() {
        driver.findElement(muayeneFormButton).click();
    }


    private static By complaintTextarea = By.xpath(
            "//label[normalize-space()='Şikayet']/ancestor::div[contains(@class,'group/complaint')]//textarea"
    );


    private static By historyTextarea = By.xpath(
            "//label[normalize-space()='Geçmiş']/ancestor::div[contains(@class,'group/history')]//textarea"
    );


    private static By examinationTextarea = By.xpath(
            "//label[normalize-space()='Muayene']/ancestor::div[contains(@class,'group/examination')]//textarea"
    );


    private static By addVitalButton = By.xpath(
            "//label[normalize-space()='Vital Bilgiler']/ancestor::div[contains(@class,'flex')]" +
                    "//button[.//span[contains(@class,'e-plus')]]"
    );




    public static void typeComplaint(String complaint) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(complaintTextarea).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(complaintTextarea).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(complaintTextarea).sendKeys(complaint);
    }


    public static void typeHistory(String history) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(historyTextarea).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(historyTextarea).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(historyTextarea).sendKeys(history);
    }


    public static void typeExamination(String examination) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(examinationTextarea).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(examinationTextarea).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(examinationTextarea).sendKeys(examination);
    }


    public static void clickAddVital() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(addVitalButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By bodyTemperatureValue = By.xpath(
            "//tr[.//span[normalize-space()='Vücut Sıcaklığı']]//input[contains(@id,'value')]"
    );

    private static By systolicValue = By.xpath(
            "//tr[.//span[normalize-space()='Sistolik Basınç']]//input[contains(@id,'value')]"
    );

    private static By spo2Value = By.xpath(
            "//tr[.//span[normalize-space()='SpO₂']]//input[contains(@id,'value')]"
    );

    private static By diastolicValue = By.xpath(
            "//tr[.//span[normalize-space()='Diyastolik Basınç']]//input[contains(@id,'value')]"
    );

    private static By heartRateValue = By.xpath(
            "//tr[.//span[normalize-space()='Kalp Hızı']]//input[contains(@id,'value')]"
    );



    public static void setBodyTemperature(String value) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(bodyTemperatureValue).sendKeys(value);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    public static void setSystolic(String value) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(systolicValue).sendKeys(value);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    public static void setSpo(String value) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(spo2Value).sendKeys(value);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    public static void setDiastolic(String value) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(diastolicValue).sendKeys(value);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    public static void setHeartRate(String value) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(heartRateValue).sendKeys(value);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By preDiagnosisSearchIcon = By.xpath(
            "//input[@placeholder='Ön tanı ara']/following-sibling::span[contains(@class,'e-ddl-icon')]"
    );

    public static void clickPreDiagnosisSearchIcon() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(preDiagnosisSearchIcon).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By preDiagnosisOption(String text) {
        return By.xpath(
                "//ul[@role='listbox']//li[@role='option' and normalize-space()='" + text + "']"
        );
    }

    public static void selectPreDiagnosisOption(String text) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(preDiagnosisOption(text)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By saveVitalButton = By.xpath("//div[contains(@class,'justify-end')]//button[normalize-space()='Kaydet']");


    public static void saveVitalValues() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(saveVitalButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By treatmentPlanTextarea = By.xpath(
            "//label[normalize-space()='Tedavi Planı ve Öneriler']" +
                    "/ancestor::div[contains(@class,'group/treatmentplan')]//textarea"
    );


    private static By prescriptionAddButton = By.xpath(
            "//label[normalize-space()='Reçete']/following-sibling::button"
    );


    private static By painYesButton = By.xpath(
            "//label[normalize-space()='Ağrı']" +
                    "/ancestor::div[contains(@class,'flex')]" +
                    "//label[normalize-space()='Evet']"
    );


    private static By psychologicalCalmButton = By.xpath(
            "//label[normalize-space()='Psikolojik Durum']" +
                    "/ancestor::div[contains(@class,'flex')]" +
                    "//label[normalize-space()='Sakin']"
    );


    public static void typeTreatmentPlan(String text) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(treatmentPlanTextarea).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(treatmentPlanTextarea).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(treatmentPlanTextarea).sendKeys(text);
    }


    public static void clickPrescriptionAddButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(prescriptionAddButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    public static void clickPainYes() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(painYesButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    public static void selectPsychologicalCalm() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(psychologicalCalmButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }



    private static By drugSearchInput = By.xpath(
            "//input[@placeholder='İlaç Ara' and @data-testid='treatment-drug-search']"
    );


    public static void searchDrug(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(drugSearchInput).sendKeys(Keys.ENTER);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(drugSearchInput).sendKeys(name);
    }


    private static By drugOption(String name) {
        return By.xpath(
                "//div[contains(@class,'text-sm') and contains(normalize-space(),'" + name + "')]"
        );
    }

    public static void selectDrugByName(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(drugOption(name)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By specialDrugTab = By.xpath(
            "//label[normalize-space()='Özel İlaçlar']"
    );

    public static void clickSpecialDrugTab() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(specialDrugTab).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By specialDrugSearchInput = By.xpath(
            "(//input[@data-testid='treatment-drug-search'])[1]"
    );

    public static void searchSpecialDrug(String text) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(specialDrugSearchInput).sendKeys(Keys.ENTER);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(specialDrugSearchInput).clear();
        driver.findElement(specialDrugSearchInput).sendKeys(text);
        driver.findElement(specialDrugSearchInput).sendKeys(Keys.ENTER);

    }


    private static By specialDrugOption(String name) {
        return By.xpath(
                "//div[@data-testid='drug-item-0']//div[contains(normalize-space(),'" + name + "')]"
        );
    }

    public static void selectSpecialDrugByName(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(specialDrugOption(name)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By saveButtonReçete = By.xpath(
            "//form[@id='prescription-form']//button[@type='submit' and normalize-space()='Kaydet']"
    );

    public static void clickSaveButtonReçete() {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
        driver.findElement(saveButtonReçete).click();
        try { Thread.sleep(1000); } catch (Exception ignored) {}
    }

    private static By surgeryReportButton = By.xpath(
            "//button[normalize-space()='Ameliyat Raporu']"
    );


    public static void clickSurgeryReportButton() {

        driver.findElement(surgeryReportButton).click();

    }

    private static By surgeryTimeIcon = By.xpath(
            "//label[normalize-space()='Ameliyat Saati']/following::span[contains(@class,'e-time-icon')][1]"
    );

    private static By surgeryTimeOption(String time) {
        return By.xpath("//li[@role='option' and normalize-space()='" + time + "']");
    }

    public static void clickSurgeryTimeIcon() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(surgeryTimeIcon).click();

        try { Thread.sleep(800); } catch (Exception ignored) {}
    }

    public static void selectSurgeryTime(String time) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(surgeryTimeOption(time)).click();
        try { Thread.sleep(800); } catch (Exception ignored) {}
    }



    private static By surgeryTeamTextarea = By.xpath(
            "//label[normalize-space()='Ameliyat Ekibi (Cerrah, Asistan, Aneztezist)']" +
                    "/ancestor::div[contains(@class,'flex flex-col')]//textarea"
    );


    public static void typeSurgeryTeam(String teamText) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(surgeryTeamTextarea).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(surgeryTeamTextarea).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(surgeryTeamTextarea).sendKeys(teamText);
    }



    private static By preOpDiagnosisInput = By.xpath(
            "//label[normalize-space()='Ameliyat Öncesi Tanısı']" +
                    "/following-sibling::span//input"
    );


    public static void typePreOpDiagnosis(String diagnosis) {
        driver.findElement(preOpDiagnosisInput).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(preOpDiagnosisInput).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(preOpDiagnosisInput).sendKeys(diagnosis);
    }




    private static By postOpDiagnosisInput = By.xpath(
            "//label[normalize-space()='Ameliyat Sonrası Tanısı']" +
                    "/following-sibling::span//input"
    );


    public static void typePostOpDiagnosis(String diagnosis) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(postOpDiagnosisInput).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(postOpDiagnosisInput).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(postOpDiagnosisInput).sendKeys(diagnosis);
    }




    private static By samplesTakenTextarea = By.xpath(
            "//label[normalize-space()='Alınan Numuneler']" +
                    "/following-sibling::div//textarea"
    );


    public static void typeSamplesTaken(String samples) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(samplesTakenTextarea).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(samplesTakenTextarea).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(samplesTakenTextarea).sendKeys(samples);
    }




    private static By perioperativeComplicationsTextarea = By.xpath(
            "//label[normalize-space()='Periperatif Komplikasyonlar']" +
                    "/following-sibling::div//textarea"
    );


    public static void typePerioperativeComplications(String complications) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(perioperativeComplicationsTextarea).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(perioperativeComplicationsTextarea).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(perioperativeComplicationsTextarea).sendKeys(complications);
    }




    private static By bloodLossTransfusionTextarea =By.xpath(
            "//label[normalize-space()='Kaybedilen ve Transfüzyon Yapılan Kan Miktarı']" +
                    "/following-sibling::div//textarea"
    );


    public static void typeBloodLossAndTransfusion(String text) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(bloodLossTransfusionTextarea).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(bloodLossTransfusionTextarea).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(bloodLossTransfusionTextarea).sendKeys(text);
    }




    private static By drainsTubesSondaTextarea = By.xpath(
            "//label[normalize-space()='Ameliyatta Konulan Dren / Tüp / Sonda']" +
                    "/following-sibling::div//textarea"
    );


    public static void typeDrainsTubesSonda(String text) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(drainsTubesSondaTextarea).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(drainsTubesSondaTextarea).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(drainsTubesSondaTextarea).sendKeys(text);
    }




    private static By pressureEvaluationButton = By.xpath(
            "//button[normalize-space()='Basınç Değerlendirme']"
    );

    public static void clickPressureEvaluationButton() {

        driver.findElement(pressureEvaluationButton).click();
    }


    private static By cokSinirliCheckbox = By.xpath(
            "//span[normalize-space()='Çok Sınırlı']/preceding-sibling::span/preceding-sibling::input"
    );

    public static void clickCokSinirliCheckbox() {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
        driver.findElement(cokSinirliCheckbox).click();
    }

    private static By checkboxByLabel(String labelText) {
        return By.xpath("//span[@class='e-label' and normalize-space()='" + labelText + "']/preceding-sibling::input");
    }

    public static void clickCheckbox(String labelText) {
        try { Thread.sleep(1500); } catch (Exception ignored) {}
        driver.findElement(checkboxByLabel(labelText)).click();

    }



    private static By saveTemplateButton = By.xpath(
            "//button[normalize-space()='Şablona Kaydet']"
    );


    public static void clickSaveTemplateButton() {
        try { Thread.sleep(1500); } catch (Exception ignored) {}
        driver.findElement(saveTemplateButton).click();
    }



    private static By templateNameInput = By.xpath(
            "//label[normalize-space()='Şablon Adı']" +
                    "/ancestor::div[contains(@class,'flex flex-col')]//input"
    );


    public static void typeTemplateName(String templateName) {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
        driver.findElement(templateNameInput).click();
        try { Thread.sleep(500); } catch (Exception ignored) {}
        driver.findElement(templateNameInput).clear();
        try { Thread.sleep(500); } catch (Exception ignored) {}
        driver.findElement(templateNameInput).sendKeys(templateName);
    }


    private static By modalSaveButton = By.xpath(
            "//div[contains(@id,'dialog')]" +
                    "//button[@type='submit' and normalize-space()='Kaydet']"
    );



    public static void clickTemplateSaveButton() {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
        driver.findElement(modalSaveButton).click();
    }


    private static By openTemplateButton = By.xpath(
            "//button[.//span[contains(@class,'hgo-notes-01')]]"
    );
    public static void clickOpenTemplateButton() {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
        driver.findElement(openTemplateButton).click();
    }


    private static By generalSurgeryTemplate = By.xpath(
            "//p[normalize-space()='Genel Ameliyat Şablonu']"
    );
    public static void clickGeneralSurgeryTemplate() {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
        driver.findElement(generalSurgeryTemplate).click();
    }



    private static By applyTemplateButton = By.xpath(
            "//button[normalize-space()='Uygula']"
    );
    public static void clickApplyTemplateButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(applyTemplateButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By signButton = By.xpath(
            "//button[normalize-space()='İmzala']"
    );
    public static void clickSignButton() {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
        driver.findElement(signButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By lockClosedButton = By.xpath(
            "//button[.//span[contains(@class,'hio-lock-closed')]]"
    );
    public static void clickLockIconButton() {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
        driver.findElement(lockClosedButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}

    }
    private static By deleteIconButton = By.xpath(
            "//button[contains(@class,'e-round') and contains(@class,'e-slate-button') and .//span[contains(@class,'e-trash')]]"
    );
    public static void clickDeleteIconButton() {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
        driver.findElement(deleteIconButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By bodyMeasurementsArrowButton = By.xpath(
            "//div[.//p[normalize-space()='Vücut Ölçümleri']]//button[.//span[contains(@class,'hio-arrow-rtl')]]"
    );
    public static void clickBodyMeasurementsArrow() {
        driver.findElement(bodyMeasurementsArrowButton).click();
    }


    private static By heightInput = By.xpath(
            "//label[normalize-space()='Boy']/following::input[@role='spinbutton'][1]"
    );
    public static void typeHeight(String height) {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
        driver.findElement(heightInput).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(heightInput).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(heightInput).sendKeys(height);
    }


    private static By weightInput = By.xpath(
            "//label[normalize-space()='Kilo']/following::input[@role='spinbutton'][1]"
    );
    public static void typeWeight(String weight) {
       try { Thread.sleep(1000); } catch (Exception ignored) {}
        driver.findElement(weightInput).click();
       try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(weightInput).clear();
       try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(weightInput).sendKeys(weight);
    }

    private static By saveMeasurementsButton = By.xpath(
            "//button[@type='submit' and normalize-space()='Kaydet']"
    );
    public static void clickSaveMeasurements() {
        try { Thread.sleep(1500); } catch (Exception ignored) {}
        driver.findElement(saveMeasurementsButton).click();
    }


    private static By allergiesArrowButton = By.xpath(
            "//p[normalize-space()='Alerjiler (0)']" +
                    "/ancestor::div[contains(@class,'w-full flex items-start justify-between')]" +
                    "//button[.//span[contains(@class,'hio hio-arrow-rtl')]]"
    );

    public static void clickAllergiesAddButton() {
        try { Thread.sleep(1500); } catch (Exception ignored) {}
       driver.findElement(allergiesArrowButton).click();
    }


    private static By allergyTypeDropdown = By.xpath(
            "//h4[normalize-space()='Alerjiler']" +
                    "/ancestor::div[contains(@class,'rounded-lg')]" +
                    "//input[contains(@class,'e-dropdownlist') and @placeholder='Seçiniz']"
    );


    public static void clickAllergyTypeDropdownInsidePanel() {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
        driver.findElement(allergyTypeDropdown).click();
        try { Thread.sleep(1000); } catch (Exception ignored) {}
    }
    private static By allergyTypeOption(String text) {
        return By.xpath("//li[@role='option' and normalize-space()='" + text + "']");
    }
    public static void selectAllergyType(String type) {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
        driver.findElement(allergyTypeOption(type)).click();
    }


    private static By sectionPlusButton(String sectionTitle) {
        return By.xpath(
                "//h4[normalize-space()='" + sectionTitle + "']" +
                        "/ancestor::div[contains(@class,'rounded-lg')]" +
                        "//button[.//i[contains(@class,'hio hio-plus')]]"
        );
    }

    public static void clickSectionPlusButton(String sectionTitle) {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
       driver.findElement(sectionPlusButton(sectionTitle)).click();
    }



    private static By allergyNameIcon = By.xpath(
            "//h4[normalize-space()='Alerjiler']" +
                    "/ancestor::div[contains(@class,'bg-primary-50')]" +
                    "//input[contains(@id,'combobox') and contains(@class,'e-combobox')]" +
                    "/following-sibling::span[contains(@class,'e-input-group-icon')]"
    );

    public static void clickAllergyNameIcon() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(allergyNameIcon).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }



    private static By allergyNameOption(String name) {
        return By.xpath(
                "//ul[contains(@class,'e-list-parent') and @role='listbox']" +
                        "//li[@role='option' and normalize-space()='" + name + "']"
        );
    }


    public static void selectAllergyName(String name) {
        try { Thread.sleep(1000); } catch (Exception ignored) {}
       driver.findElement(allergyNameOption(name)).click();
    }



    private static final By ekleButton = By.xpath(
            "//h4[normalize-space()='Alerjiler']/ancestor::div[contains(@class,'bg-primary-50')]//button[@type='submit' and .//span[contains(@class,'e-plus')]]"
    );

    public static void clickEkleButton() {
        try { Thread.sleep(1500); } catch (Exception ignored) {}
        driver.findElement(ekleButton).click();
    }

    private static final By duzenleButton = By.xpath(
            "//i[contains(@class,'e-edit')]/ancestor::button"
    );

    public static void clickEditButton() {
        try { Thread.sleep(1500); } catch (Exception ignored) {}
        driver.findElement(duzenleButton).click();
    }
    private static final By unlemButton = By.xpath(
            "//button[contains(@class,'e-icon-btn') and contains(.,'!')]"
    );

    public static void clickUnlemButton() {
        try { Thread.sleep(1500); } catch (Exception ignored) {}
        driver.findElement(unlemButton).click();
    }
    private static final By guncelleButton = By.xpath(
            "//button[@type='submit' and contains(.,'Güncelle')]"
    );

    public static void clickGuncelleButton() {
        try { Thread.sleep(1500); } catch (Exception ignored) {}
        driver.findElement(guncelleButton).click();
    }
    private static final By deleteButton = By.xpath(
            "//i[contains(@class,'e-trash')]/ancestor::button"
    );

    public static void clickDeleteButton() {
        try { Thread.sleep(1500); } catch (Exception ignored) {}
       driver.findElement(deleteButton).click();
    }




    private static By habitNameIcon = By.xpath(
            "//h4[normalize-space()='Alışkanlıklar']" +
                    "/ancestor::div[contains(@class,'bg-primary-50')]" +
                    "//input[contains(@id,'combobox') and contains(@class,'e-combobox')]" +
                    "/following-sibling::span[contains(@class,'e-input-group-icon')]"
    );


    private static By habitNameOption(String name) {
        return By.xpath(
                "//ul[contains(@class,'e-list-parent') and @role='listbox']" +
                        "//li[@role='option' and normalize-space()='" + name + "']"
        );
    }

    public static void clickHabitNameIcon() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(habitNameIcon).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    public static void selectHabitName(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(habitNameOption(name)).click();
       try { Thread.sleep(2000); } catch (Exception ignored) {}
    }



    private static By frequencyTypeIcon = By.xpath(
            "//h4[normalize-space()='Alışkanlıklar']" +
                    "/ancestor::div[contains(@class,'bg-primary-50')]" +
                    "//input[@placeholder='Sıklık Tipi']" +
                    "/following-sibling::span[contains(@class,'e-ddl-icon')]"
    );


    private static By frequencyTypeOption(String text) {
        return By.xpath(
                "//ul[contains(@class,'e-list-parent') and @role='listbox']" +
                        "//li[@role='option' and normalize-space()='" + text + "']"
        );
    }

    public static void clickFrequencyTypeIcon() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
      driver.findElement(frequencyTypeIcon).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    public static void selectFrequencyType(String text) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(frequencyTypeOption(text)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }



    private static By frequencyValueInput = By.xpath(
            "//h4[normalize-space()='Alışkanlıklar']" +
                    "/ancestor::div[contains(@class,'bg-primary-50')]" +
                    "//input[@placeholder='Sıklık']"
    );

    public static void typeFrequencyValue(String value) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(frequencyValueInput).sendKeys(value);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By usageUnitIcon = By.xpath(
            "//h4[normalize-space()='Alışkanlıklar']" +
                    "/ancestor::div[contains(@class,'bg-primary-50')]" +
                    "//input[@placeholder='Kullanım Birimi']" +
                    "/following-sibling::span[contains(@class,'e-ddl-icon')]"
    );


    private static By usageUnitOption(String unit) {
        return By.xpath(
                "//ul[contains(@class,'e-list-parent') and @role='listbox']" +
                        "//li[@role='option']" +
                        "[normalize-space()='" + unit + "']"
        );
    }

    public static void clickUsageUnitIcon() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(usageUnitIcon).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    public static void selectUsageUnit(String unit) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(usageUnitOption(unit)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By patientHistoryCloseIcon = By.xpath(
            "//h3[normalize-space()='Hasta Özgeçmişi']" +
                    "/ancestor::div[contains(@class,'e-dlg-header-content')]" +
                    "//button[contains(@class,'e-dlg-closeicon-btn')]"
    );

    public static void clickPatientHistoryCloseIcon() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(patientHistoryCloseIcon).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By addHabitsButton = By.xpath(
            "//h4[normalize-space()='Alışkanlıklar']" +
                    "/ancestor::div[contains(@class,'rounded-lg')]" +
                    "//button[@type='submit' and contains(.,'Ekle')]"
    );

    public static void clickHabitsAddButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(addHabitsButton).click();
        try { Thread.sleep(500); } catch (Exception ignored) {}
    }




    private static By vaccineScheduleArrowButton = By.xpath(
            "//p[normalize-space()='Aşı Takvimi']" +
                    "/ancestor::div[contains(@class,'bg-white')]" +
                    "//button[.//span[contains(@class,'hio-arrow-rtl')]]"
    );

    public static void clickVaccineScheduleArrowButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(vaccineScheduleArrowButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By addVaccineButton = By.xpath(
            "//button[.//span[contains(@class,'e-plus')] and normalize-space()='Aşı Ekle']"
    );

    public static void clickAddVaccineButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(addVaccineButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By vaccineDropdownIcon = By.xpath(
            "//label[normalize-space()='Aşı']" +
                    "/ancestor::div[contains(@class,'e-form-group')]" +
                    "//span[contains(@class,'e-ddl-icon')]"
    );

    public static void clickVaccineDropdownIcon() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(vaccineDropdownIcon).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By vaccineOption(String vaccineName) {
        return By.xpath(
                "//ul[contains(@class,'e-list-parent') and @role='listbox']" +
                        "//li[@role='option' and normalize-space()='" + vaccineName + "']"
        );
    }

    public static void selectVaccine(String vaccineName) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(vaccineOption(vaccineName)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By doseDropdownIcon = By.xpath(
            "//label[normalize-space()='Doz']" +
                    "/ancestor::div[contains(@class,'e-form-group')]" +
                    "//span[contains(@class,'e-ddl-icon')]"
    );

    public static void clickDoseDropdownIcon() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(doseDropdownIcon).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By doseOption(String doseText) {
        return By.xpath(
                "//ul[contains(@class,'e-list-parent') and @role='listbox']" +
                        "//li[@role='option' and normalize-space()='" + doseText + "']"
        );
    }

    public static void selectDose(String doseText) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(doseOption(doseText)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By vaccineSaveButton = By.xpath(
            "//button[normalize-space()='Kaydet' and contains(@class,'e-btn') and contains(@class,'e-primary')]"
    );

    public static void clickVaccineSaveButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(vaccineSaveButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By vaccineDialogCloseIcon = By.xpath(
            "//div[contains(@class,'e-dlg-header-content')]" +
                    "[.//div[contains(@class,'e-dlg-header') and normalize-space()='Aşı Takvimi']]" +
                    "//button[@title='Kapat' or @aria-label='Close']"
    );

    public static void clickVaccineDialogCloseIcon() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(vaccineDialogCloseIcon).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

}
