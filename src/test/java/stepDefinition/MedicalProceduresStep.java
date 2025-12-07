package stepDefinition;

import Pages.MedicalProceduresPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.Assert.assertTrue;

public class MedicalProceduresStep {

    @Then("User should be on Medical Procedures page")
    public void userIsOnMedicalProceduresPage() {
        assertTrue(MedicalProceduresPage.isOnMedicalProceduresPage());
    }

    @When("User clicks Definitions menu")
    public void userClicksDefinitionsMenu() {
        MedicalProceduresPage.clickDefinitionsMenu();
    }

    @Then("Definitions page should open")
    public void definitionsPageShouldOpen() {
        assertTrue(MedicalProceduresPage.isOnDefinitionsPage());
    }

    @When("User clicks Add New button")
    public void userClicksAddNewButton() {
        MedicalProceduresPage.clickAddNewButton();
    }

    @When("User types {string} into the Name input box")
    public void userTypesIntoTheNameInputBox(String name) {
        MedicalProceduresPage.typeName(name);
    }

    @When("User types {string} into the Barcode input box")
    public void userTypesIntoTheBarcodeInputBox(String barcode) {
        MedicalProceduresPage.typeBarcode(barcode);
    }

    @When("User selects {string} as prescription type")
    public void userSelectsAsPrescriptionType(String type) {
        MedicalProceduresPage.selectPrescriptionType(type);
    }

    @When("User clicks Save button on Definitions form")
    public void userClicksSaveButtonOnDefinitionsForm() {
        MedicalProceduresPage.clickSaveButtonOnDefinitionsForm();
    }


    @When("User types {string} into the Name text box")
    public void userTypesIntoTheNameTextBox(String value) {
        MedicalProceduresPage.typeNameInFilter(value);
    }

    @When("User clicks search icon")
    public void userClicksSearchIcon() {
        MedicalProceduresPage.clickSearchIcon();
    }

    @When("User opens action menu for {string}")
    @When("User clicks three dots next to {string}")
    public void userOpensActionMenuFor(String name) {
        MedicalProceduresPage.openActionMenuFor(name);
    }

    @When("User clicks Edit button in action menu")
    public void userClicksEditButtonInActionMenu() {
        MedicalProceduresPage.clickEditButton();
    }

    @When("User updates name to {string}")
    public void userUpdatesNameTo(String newValue) {
        MedicalProceduresPage.clearAndTypeName(newValue);
    }

    @When("User clicks Save button on Edit form")
    public void userClicksSaveButtonOnEditForm() {
        MedicalProceduresPage.clickSaveButtonOnEditForm();
    }

    @When("User clicks Deactivate button")
    public void userClicksDeactivateButton() {
        MedicalProceduresPage.clickDeactivate();
    }

    @When("User clicks Yes button")
    public void userClicksYesbutton() {
        MedicalProceduresPage.clickYes();
    }

    @When("User clicks filter icon")
    public void userClicksFilterIcon() {
        MedicalProceduresPage.clickFilterIcon();
    }

    @When("User selects {string} from Status filter")
    public void userSelectsFromStatusFilter(String status) {
        MedicalProceduresPage.selectStatusFilter(status);
    }

    @When("User clicks Apply button")
    public void userClicksApplyButton() {
        MedicalProceduresPage.clickApplyButton();
    }

    @When("User clicks Examination is a mandatory field menu")
    public void userClicksExaminationIsAMandatoryFieldMenu() {
        MedicalProceduresPage.clickExaminationButton();
    }

    @Then("Examination is a mandatory field page should open")
    public void examinationIsAMandatoryFieldPageShouldOpen() {
        assertTrue(MedicalProceduresPage.isOnExaminationPage());
    }

    @When("User opens Departments dropdown")
    public void userOpensDepartmentsDropdown() {
        MedicalProceduresPage.clickDepartmentDropdown();
    }


    @When("User selects {string} from Departments")
    public void userSelectsFromDepartments(String department) {
        MedicalProceduresPage.selectDepartmentOption(department);
    }

    @When("User opens examination action menu for {string}")
    public void userOpensExaminationActionMenuFor(String name) {
        MedicalProceduresPage.openExaminationActionMenuFor(name);
    }

    @When("User clicks Delete button")
    public void userClicksDeleteButton() {
        MedicalProceduresPage.clickDelete();
    }

    @When("User opens date range picker")
    public void userOpensDateRangePicker() {
        MedicalProceduresPage.openDateRangePicker();
    }

    @When("User selects {string} date range preset")
    public void userSelectsDateRangePreset(String preset) {
        MedicalProceduresPage.selectDatePreset(preset);
    }


    @When("User clicks Clear button")
    public void userClicksClearButton() {
        MedicalProceduresPage.clickClearButton();
    }

    @When("User opens Doctors dropdown")
    public void userOpensDoctorsDropdown() {
        MedicalProceduresPage.openDoctorsDropdown();
    }

    @When("User selects {string} doctor")
    public void userSelectsDoctor(String doctorName) {
        MedicalProceduresPage.selectDoctor(doctorName);
    }

    @When("User clicks Detail button")
    public void userClicksDetailButton() {
        MedicalProceduresPage.clickDetailButton();
    }



}