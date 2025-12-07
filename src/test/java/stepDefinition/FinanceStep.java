package stepDefinition;

import Pages.FinancePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;

public class FinanceStep {

    @When("User clicks Finans box")
    public void userClicksFinansBox() {
        FinancePage.clickFinanceBox();
    }

    @When("User opens account dropdown")
    public void userOpensAccountDropdown() {
        FinancePage.clickaccountDropdown();
    }

    @When("User selects {string} hospital")
    public void userSelectsHospital(String hospital) {
        FinancePage.selectHospital(hospital);
    }

    @When("User clicks account page")
    public void userClicksAccountPage() {
        FinancePage.clickHesaplarMenu();
    }

    @When("User opens commercial Type dropdown")
    public void userOpensCommercialTypeDropdown() {
        FinancePage.clickCommercialTypeDropdown();
    }

    @When("User selects {string} commercial Type")
    public void userSelectsCommercialType(String commercialType) {
        FinancePage.selectCommercialType(commercialType);
    }

    @When("User types tax number {string}")
    public void userTypesTaxNumber(String number) {
        FinancePage.typeTaxNumber(number);
    }

    @When("User types tax office {string}")
    public void userTypesTaxOffice(String office) {
        FinancePage.typeTaxOffice(office);
    }

    @When("User types URN {string}")
    public void userTypesUrn(String urn) {
        FinancePage.typeUrn(urn);
    }

    @When("User opens E-Fatura scenario dropdown")
    public void userOpensInvoiceScenarioDropdown() {
        FinancePage.openInvoiceScenarioDropdown();
    }

    @When("User selects invoice scenario {string}")
    public void userSelectsInvoiceScenario(String scenario) {
        FinancePage.selectInvoiceScenario(scenario);
    }

    @When("User expands Address section")
    public void userExpandsAddressSection() {
        FinancePage.clickAddressAccordion();
    }
    @When("User opens country dropdown")
    public void userOpensCountryDropdown() {
        FinancePage.clickCountryDropdown();
    }

    @When("User filters country with {string}")
    public void userFiltersCountryWith(String value) {
        FinancePage.typeCountryFilter(value);
    }

    @When("User selects country {string}")
    public void userSelectsCountry(String countryName) {
        FinancePage.selectCountry(countryName);
    }

    @When("User clicks Custom Currency menu")
    public void userClicksCustomCurrencyMenu() {
        FinancePage.clickCustomCurrencyMenu();
    }

    @When("User opens Target Currency dropdown")
    public void userOpensTargetCurrencyDropdown() {
        FinancePage.clickTargetCurrencyDropdown();
    }

    @When("User selects {string} as Target Currency")
    public void userSelectsTargetCurrency(String name) {
        FinancePage.selectTargetCurrency(name);
    }

    @When("User types {string} into Currency Rate input")
    public void userTypesIntoCurrencyRateInput(String value) {
        FinancePage.typeCurrencyRate(value);
    }

    @When("User selects source currency {string}")
    public void userSelectsSourceCurrency(String currency) {
        FinancePage.selectSourceCurrency(currency);
    }

    @When("User clicks Pos Devices menu")
    public void userClicksPosDevicesMenu() {
        FinancePage.clickPosDevicesMenu();
    }

    @When("User types {string} into Code text box")
    public void userTypesIntoCodeTextBox(String code) {
        FinancePage.typeCode(code);
    }

    @When("User types {string} into Name text box")
    public void userTypesIntoNameTextBox(String name) {
        FinancePage.typeName(name);
    }

    @When("User edits Name text box with {string}")
    public void userEditsNameTextBoxWith(String newName) {
        FinancePage.editName(newName);
    }


    @When("User clicks  branch Account page")
    public void clickSubeHesaplariMenu() {
        FinancePage.clickSubeHesaplariMenu();
    }

    @When("User clicks Raporlar menu")
    public void clickRaporlarMenu() {
        FinancePage.clickRaporlarMenu();
    }

    @And("User types {string} into Invoice No text box")
    public void userTypesIntoInvoiceNoTextBox(String invoiceNo) {
        FinancePage.typeInvoiceNo(invoiceNo);
    }

    @When("User opens action dropdown for invoice")
    public void userOpensActionDropdownForInvoice() {
        FinancePage .openRecordActionMenu();
    }

    @And("User clicks Detayli Goruntule option")
    public void userClicksDetayliGoruntuleOption() {
        FinancePage.clickDetayliGoruntule();
    }

    @When("User clicks Odeme Listesi menu")
    public void userClicksOdemeListesiMenu() {
        FinancePage.openOdemeListesiMenu();
    }

}
