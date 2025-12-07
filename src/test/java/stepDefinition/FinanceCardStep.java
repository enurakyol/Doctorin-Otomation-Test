package stepDefinition;

import Pages.FinanceCardPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;

public class FinanceCardStep {
    @When("User clicks the add button in Service List section")
    public void user_clicks_the_add_button_in_service_list_section() {
        FinanceCardPage.clickAddServiceButton();
    }

    @When("User types {string} into Service Search box")
    public void user_types_into_service_search_box(String text) {
        FinanceCardPage.typeServiceSearch(text);
    }

    @When("User selects {string} service from the list")
    public void user_selects_service_from_the_list(String serviceName) {
        FinanceCardPage.selectService(serviceName);
    }

    @When("User types {string} into Service Quantity box")
    public void user_types_into_service_quantity_box(String value) {
        FinanceCardPage.typeNumericValue(value);
    }

    @When("User deletes {string} service")
    public void user_deletes_service(String name) {
        FinanceCardPage.deleteService(name);
    }

    @When("User clicks Save Template button")
    public void user_clicks_save_template_button() {
        FinanceCardPage.clickSaveTemplateButton();
    }

    @When("User types {string} into Title box")
    public void user_types_into_title_box(String text) {
        FinanceCardPage.typeTitle(text);
    }

    @When("User clicks Save Template in modal")
    public void user_clicks_save_template_in_modal() {
        FinanceCardPage.clickSaveTemplateModalButton();
    }

    @When("User clicks Templates tab")
    public void user_clicks_templates_tab() {
        FinanceCardPage.clickTemplatesTab();
    }


    @When("User types {string} into Template Search box")
    public void user_types_into_service_template_box(String text) {
        FinanceCardPage.typeTemplateSearch(text);
    }

    @When("User selects {string} Template from the list")
    public void user_selects_template_from_the_list(String serviceName) {
        FinanceCardPage.selectTemplate(serviceName);
    }


    @And("User cancels service item")
    public void user_cancels_service_item() {
        FinanceCardPage.clickCancelServiceMenuItem();
    }

    @When("User clicks Therapy Plan add icon")
    public void user_clicks_therapy_plan_add_icon() {
        FinanceCardPage.clickTherapyPlanAddButton();
    }

    @When("User clicks three dots on {string} service")
    public void user_clicks_three_dots_on_service(String serviceName) {
        FinanceCardPage.clickServiceThreeDots(serviceName);
    }



    @When("User types {string} into Treatment Package search box")
    public void userTypesIntoTreatmentPackageSearchBox(String text) {
        FinanceCardPage.typeTreatmentPackageSearch(text);
    }

    @When("User selects {string} treatment package from list")
    public void userSelectsTreatmentPackageFromList(String packageName) {
        FinanceCardPage.selectTreatmentPackage(packageName);
    }

    @When("User clicks indirm add icon")
    public void user_clicks_indirm_add_icon() {
        FinanceCardPage.clickindirimButton();
    }

    @When("User clicks Create Invoice button")
    public void userClicksCreateInvoiceButton() {
        FinanceCardPage.clickCreateInvoiceButton();
    }

    @When("User types {string} into Installment input")
    public void userTypesIntoInstallmentInput(String value) {
        FinanceCardPage.typeInstallmentValue(value);
    }


    @When("User clicks Advance add icon")
    public void user_clicks_advance_add_icon() {
        FinanceCardPage.clickadvanceButton();
    }

    @When("User enters {string} into Amount input")
    public void userEntersIntoAmountInput(String amount) {
        FinanceCardPage.typeAmount(amount);
    }

    @When("User clicks Credit Card tab")
    public void userClicksCreditCardTab() {
        FinanceCardPage.clickCreditCardTab();
    }

    @When("User clicks transfer tab")
    public void userClickstransferab() {
        FinanceCardPage.clicktransferTab();
    }

    @When("User selects {string} from currency dropdown")
    public void userSelectsCurrency(String currency) {
        FinanceCardPage.selectCurrency(currency);
    }

    @When("User clicks Advance")
    public void user_clicks_advance() {
        FinanceCardPage.clickadvance();
    }

    @When("User clicks three dots on {string} balance")
    public void userClicksThreeDotsOnBalance(String balanceText) {
        FinanceCardPage.clickPaymentThreeDots(balanceText);
    }
    @When("User clicks cancel option")
    public void userClicksCancelOption() {
        FinanceCardPage.clickCancelOption();
    }

    @When("User clicks edit option")
    public void userClicksEditOption() {
        FinanceCardPage.clickEditOption();
    }

    @When("User clicks return option")
    public void userClicksReturnOption() {
        FinanceCardPage.clickReturnOption();
    }

    @When("User clicks Invoice Payment add icon")
    public void userClicksInvoicePaymentAddIcon() {
        FinanceCardPage.clickPaymentAddButton();
    }

    @When("User clicks plus add icon")
    public void userClicksPlusAddIcon() {
        FinanceCardPage.clickGlobalAddButton();
    }

    @When("User clicks Avans tab")
    public void userClicksAvansTab() {
        FinanceCardPage.clickAvansTab();
    }

    @When("User enters amount {string}")
    public void userEntersAmount(String value) {
        FinanceCardPage.typenumeric(value);
    }

    @When("User clicks Cash tab")
    public void userClicksCashTab() {
        FinanceCardPage.clickCashTab();
    }


    @When("User clicks Randevu")
    public void user_clicks_randevu() {
        FinanceCardPage.clickrandevuButton();
    }

    @When("User clicks Medipol tab")
    public void userClicksMedipolTab() {
        FinanceCardPage.clickMedipolTab();
    }

    @When("User clicks Invoice add icon")
    public void userClicksInvoiceAddIcon() {
        FinanceCardPage.clickInvoiceAdd();
    }


    @When("User clicks Kurum tab")
    public void userClicksKurumTab() {
        FinanceCardPage.clickKurumTab();
    }

    @When("User closes tab")
    public void userClosesTab() {
        FinanceCardPage.clickCloseButton();
    }



    @When("User clicks Hasta Notu close button")
    public void userClicksHastaNotuCloseButton() {
        FinanceCardPage.clickHastaNotuClose();
    }


    @When("User clicks right arrow on {string} tab")
    public void userClicksRightArrowOnTab(String tabName) {
        FinanceCardPage.clickTabRightArrow(tabName);
    }

    @When("User enters appointment date {string}")
    public void userEntersAppointmentDate(String date) {
        FinanceCardPage.typeAppointmentDate(date);
    }



    @When("User expands patient note section")
    public void userExpandsPatientNoteSection() {
        FinanceCardPage.clickHastaNotuToggle();
    }

    @When("User types {string} into patient note")
    public void userTypesIntoPatientNote(String note) {
        FinanceCardPage.typePatientNote(note);
    }

    @When("User clicks bag icon button")
    public void userClicksBagIconButton() {
        FinanceCardPage.clickBagButton();
    }


    @When("User clicks Payment Receive option")
    public void userClicksPaymentReceiveOption() {
        FinanceCardPage.clickPaymentReceive();
    }

    @When("User clicks Payment Receive button two")
    public void userClicksPaymentReceiveButtontwo() {
        FinanceCardPage.clickPaymentReceivetwo();
    }
    @When("User clicks invoice three dots")
    public void userClicksInvoiceThreeDots() {
        FinanceCardPage.clickInvoiceThreeDots();
    }

    @When("User clicks date picker icon")
    public void userClicksDatePickerIcon() {
        FinanceCardPage.clickDatePickerIcon();
    }

}
