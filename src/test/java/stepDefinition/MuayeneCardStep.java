package stepDefinition;

import Pages.MuayeneCardPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;

public class MuayeneCardStep {

    @When("User clicks the Muayene link")
    public void userClicksTheMuayeneLink() {
        MuayeneCardPage.clickMuayene();
    }
    @When("User clicks the Muayene Form button")
    public void userClicksTheMuayeneFormButton() {
        MuayeneCardPage.clickMuayeneForm();
    }


    @When("User clicks the add button")
    public void userClicksTheAddButton() {
        MuayeneCardPage.addButton();
    }

    @When("User types {string} into Complaint field")
    public void userTypesIntoComplaintField(String complaint) {
        MuayeneCardPage.typeComplaint(complaint);
    }

    @When("User types {string} into History field")
    public void userTypesIntoHistoryField(String history) {
        MuayeneCardPage.typeHistory(history);
    }

    @When("User types {string} into Examination field")
    public void userTypesIntoExaminationField(String examination) {
        MuayeneCardPage.typeExamination(examination);
    }

    @When("User clicks the Add Vital button")
    public void userClicksTheAddVitalButton() {
        MuayeneCardPage.clickAddVital();
    }

    @When("User enters {string} into Body Temperature field")
    public void userEntersBodyTemp(String value) {
        MuayeneCardPage.setBodyTemperature(value);
    }

    @When("User enters {string} into Systolic field")
    public void userEntersSystolic(String value) {
        MuayeneCardPage.setSystolic(value);
    }

    @When("User enters {string} into SPO2 field")
    public void userEntersSpo(String value) {
        MuayeneCardPage.setSpo(value);
    }

    @When("User enters {string} into Diastolic field")
    public void userEntersDiastolic(String value) {
        MuayeneCardPage.setDiastolic(value);
    }

    @When("User enters {string} into Heart Rate field")
    public void userEntersHeartRate(String value) {
        MuayeneCardPage.setHeartRate(value);
    }

    @When("User clicks the pre-diagnosis search icon")
    public void userClicksPreDiagnosisSearchIcon() {
        MuayeneCardPage.clickPreDiagnosisSearchIcon();
    }

    @And("User selects {string} from pre-diagnosis list")
    public void userselectsFromPreDiagnosisList(String diagnosis) {
        MuayeneCardPage.selectPreDiagnosisOption(diagnosis);
    }


    @When("User saves vital values")
    public void userSavesVitalValues() {
        MuayeneCardPage.saveVitalValues();
    }


    @When("User types {string} into Treatment Plan field")
    public void userTypesIntoTreatmentPlanField(String text) {
        MuayeneCardPage.typeTreatmentPlan(text);
    }

    @And("User clicks Prescription Add button")
    public void userClicksPrescriptionAddButton() {
        MuayeneCardPage.clickPrescriptionAddButton();
    }

    @And("User clicks {string} for Pain")
    public void userClicksForPain(String option) {
        MuayeneCardPage.clickPainYes();
    }

    @And("User selects {string} as psychological state")
    public void userSelectsAsPsychologicalState(String state) {
        MuayeneCardPage.selectPsychologicalCalm();
    }

    @When("User clicks the Prescription add button")
    public void userClicksThePrescriptionAddButton() {
        MuayeneCardPage.clickPrescriptionAddButton();
    }

    @When("User searches {string} in drug search")
    public void userSearchesInDrugSearch(String drugName) {
        MuayeneCardPage.searchDrug(drugName);
    }


    @When("User selects {string} from drug list")
    public void userSelectsFromDrugList(String drugName) {
        MuayeneCardPage.selectDrugByName(drugName);
    }

    @When("User clicks the Special Drugs tab")
    public void userClicksTheSpecialDrugsTab() {
        MuayeneCardPage.clickSpecialDrugTab();
    }

    @When("User searches {string} in special drug search")
    public void userSearchesInSpecialDrugSearch(String drugName) {
        MuayeneCardPage.searchSpecialDrug(drugName);
    }


    @When("User selects {string} from special drug list")
    public void userSelectsFromSpecialDrugList(String drugName) {
        MuayeneCardPage.selectSpecialDrugByName(drugName);
    }
    @When("User clicks the Save button Reçete")
    public void userClicksTheSaveButtonReçete() {
        MuayeneCardPage.clickSaveButtonReçete();
    }
    @When("User clicks the Surgery Report button")
    public void userClicksTheSurgeryReportButton() {
        MuayeneCardPage.clickSurgeryReportButton();
    }

    @When("User clicks the surgery time icon")
    public void userClicksTheSurgeryTimeIcon() {
        MuayeneCardPage.clickSurgeryTimeIcon();
    }

    @When("User selects {string} as surgery time")
    public void userSelectsSurgeryTime(String time) {
        MuayeneCardPage.selectSurgeryTime(time);
    }


    @When("User types {string} into Surgery Team field")
    public void userTypesIntoSurgeryTeamField(String text) {
        MuayeneCardPage.typeSurgeryTeam(text);
    }


    @When("User types {string} into Pre-op diagnosis field")
    public void userTypesIntoPreOpDiagnosisField(String text) {
        MuayeneCardPage.typePreOpDiagnosis(text);
    }


    @When("User types {string} into Post-op diagnosis field")
    public void userTypesIntoPostOpDiagnosisField(String text) {
        MuayeneCardPage.typePostOpDiagnosis(text);
    }


    @When("User types {string} into Samples Taken field")
    public void userTypesIntoSamplesTakenField(String text) {
        MuayeneCardPage.typeSamplesTaken(text);
    }


    @When("User types {string} into Perioperative complications field")
    public void userTypesIntoPerioperativeComplicationsField(String text) {
        MuayeneCardPage.typePerioperativeComplications(text);
    }


    @When("User types {string} into Blood loss and transfusion field")
    public void userTypesIntoBloodLossAndTransfusionField(String text) {
        MuayeneCardPage.typeBloodLossAndTransfusion(text);
    }


    @When("User types {string} into Drains")
    public void userTypesIntoDrainsTubesCatheterField(String text) {
        MuayeneCardPage.typeDrainsTubesSonda(text);
    }

    @When("User clicks the Pressure Evaluation button")
    public void userClicksPressureEvaluationButton() {
        MuayeneCardPage.clickPressureEvaluationButton();
    }
    @When("User checks the Cok Sinirli checkbox")
    public void userChecksCokSinirliCheckbox() {
        MuayeneCardPage.clickCokSinirliCheckbox();
    }

    @When("User checks {string} checkbox")
    public void userChecksCheckbox(String labelText) {
        MuayeneCardPage.clickCheckbox(labelText);
    }
    @When("User clicks the Save Template button")
    public void userClicksTheSaveTemplateButton() {
        MuayeneCardPage.clickSaveTemplateButton();
    }
    @When("User types {string} into Template Name field")
    public void userTypesIntoTemplateNameField(String templateName) {
        MuayeneCardPage.typeTemplateName(templateName);
    }

    @And("User clicks the Template Save button")
    public void userClicksTheTemplateSaveButton() {
        MuayeneCardPage.clickTemplateSaveButton();
    }

    @When("User clicks the template open button")
    public void userClicksTheTemplateOpenButton() {
        MuayeneCardPage.clickOpenTemplateButton();
    }

    @When("User selects the General Surgery Template")
    public void userSelectsGeneralSurgeryTemplate() {
        MuayeneCardPage.clickGeneralSurgeryTemplate();
    }

    @When("User clicks the Apply Template button")
    public void userClicksTheApplyTemplateButton() {
        MuayeneCardPage.clickApplyTemplateButton();
    }
    @When("User clicks the Sign button")
    public void userClicksTheSignButton() {
        MuayeneCardPage.clickSignButton();
    }
    @When("User clicks the lock icon button")
    public void userClicksTheLockIconButton() {
        MuayeneCardPage.clickLockIconButton();
    }
    @When("User clicks the delete icon button")
    public void userClicksTheDeleteIconButton() {
        MuayeneCardPage.clickDeleteIconButton();
    }
    @When("User clicks the Body Measurements arrow button")
    public void userClicksTheBodyMeasurementsArrowButton() {
        MuayeneCardPage.clickBodyMeasurementsArrow();
    }
    @When("User types {string} into Height field")
    public void userTypesIntoHeightField(String value) {
        MuayeneCardPage.typeHeight(value);
    }

    @When("User types {string} into Weight field")
    public void userTypesIntoWeightField(String value) {
        MuayeneCardPage.typeWeight(value);
    }

    @When("User clicks the Measurements Save button")
    public void userClicksTheMeasurementsSaveButton() {
        MuayeneCardPage.clickSaveMeasurements();
    }
    @When("User clicks the Allergies add button")
    public void userClicksTheAllergiesAddButton() {
        MuayeneCardPage.clickAllergiesAddButton();
    }


    @When("User selects {string} from allergy type list")
    public void userSelectsFromAllergyTypeList(String type) {
        MuayeneCardPage.selectAllergyType(type);
    }
    @When("User clicks the {string} plus button")
    public void userClicksTheSectionPlusButton(String sectionTitle) {
        MuayeneCardPage.clickSectionPlusButton(sectionTitle);
    }
    @When("User clicks Allergy Type dropdown in form")
    public void userClicksAllergyTypeDropdownInForm() {
        MuayeneCardPage.clickAllergyTypeDropdownInsidePanel();
    }

    @When("User selects {string} as Allergy Type")
    public void userSelectsAsAllergyType(String typeName) {
        MuayeneCardPage.selectAllergyType(typeName);
    }

    @When("User clicks allergy name icon")
    public void userClicksAllergyNameIcon() {
        MuayeneCardPage.clickAllergyNameIcon();
    }


    @When("User selects {string} as Allergy Name")
    public void userSelectsAsAllergyName(String allergyName) {
        MuayeneCardPage.selectAllergyName(allergyName);
    }


    @When("User clicks the Ekle button")
    public void userClicksTheEkleButton() {
        MuayeneCardPage.clickEkleButton();
    }
    @When("User clicks edit button")
    public void userClicksEditButton() {
        MuayeneCardPage.clickEditButton();
    }
    @When("User clicks unlem button")
    public void userClicksUnlemButton() {
        MuayeneCardPage.clickUnlemButton();
    }
    @When("User clicks the Guncelle button")
    public void userClicksTheUpdateButton() {
        MuayeneCardPage.clickGuncelleButton();
    }
    @When("User clicks delete button")
    public void userClicksDeleteButton() {
        MuayeneCardPage.clickDeleteButton();
    }

    @When("User selects {string} as Habit Name")
    public void userSelectsAsHabitName(String habitName) {
        MuayeneCardPage.clickHabitNameIcon();
        MuayeneCardPage.selectHabitName(habitName);
    }


    @When("User selects {string} as Habit Frequency Type")
    public void userSelectsAsHabitFrequencyType(String frequencyType) {
        MuayeneCardPage.clickFrequencyTypeIcon();
        MuayeneCardPage.selectFrequencyType(frequencyType);
    }


    @When("User types {string} into Habit Frequency")
    public void userTypesIntoHabitFrequency(String frequencyValue) {
        MuayeneCardPage.typeFrequencyValue(frequencyValue);
    }


    @When("User selects {string} as Habit Usage Unit")
    public void userSelectsAsHabitUsageUnit(String usageUnit) {
        MuayeneCardPage.clickUsageUnitIcon();
        MuayeneCardPage.selectUsageUnit(usageUnit);
    }
    @When("User closes patient history popup")
    public void userClosesPatientHistoryPopup() {
        MuayeneCardPage.clickPatientHistoryCloseIcon();
    }
    @When("User clicks Add Habits button")
    public void userClicksAddHabitsButton() {
        MuayeneCardPage.clickHabitsAddButton();
    }



    @When("User opens Vaccine Schedule card")
    public void userOpensVaccineScheduleCard() {
        MuayeneCardPage.clickVaccineScheduleArrowButton();
    }

    @When("User clicks Add Vaccine button")
    public void userClicksAddVaccineButton() {
        MuayeneCardPage.clickAddVaccineButton();
    }

    @When("User opens Vaccine dropdown")
    public void userOpensVaccineDropdown() {
        MuayeneCardPage.clickVaccineDropdownIcon();
    }

    @When("User selects {string} from Vaccine list")
    public void userSelectsFromVaccineList(String vaccineName) {
        MuayeneCardPage.selectVaccine(vaccineName);
    }

    @When("User opens Dose dropdown")
    public void userOpensDoseDropdown() {
        MuayeneCardPage.clickDoseDropdownIcon();
    }

    @When("User selects {string} from Dose list")
    public void userSelectsFromDoseList(String doseText) {
        MuayeneCardPage.selectDose(doseText);
    }

    @When("User clicks Vaccine Save button")
    public void userClicksVaccineSaveButton() {
        MuayeneCardPage.clickVaccineSaveButton();
    }

    @When("User closes Vaccine Schedule dialog")
    public void userClosesVaccineScheduleDialog() {
        MuayeneCardPage.clickVaccineDialogCloseIcon();
    }



}
