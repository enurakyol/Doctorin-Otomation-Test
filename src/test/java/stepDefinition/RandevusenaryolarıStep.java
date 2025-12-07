package stepDefinition;
import Pages.FinanceCardPage;
import Pages.RandevuPage;
import Pages.RandevusenaryolarıPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import java.time.LocalDate;
public class RandevusenaryolarıStep {

    @When("User clicks Filter button")
    public void user_clicks_filter_button() {
        RandevusenaryolarıPage.clickFilterButton();
    }

    @When("User Open Sube Dropdown")
    public void user_Open_Sube_Dropdown() {
        RandevusenaryolarıPage.opensubeDropdsown();
    }

    @When("User Open departman Dropdown on randevu")
    public void user_Open_Departman_Dropdown_randevu() {
        RandevusenaryolarıPage.openrandevudepartmanDropdsown();
    }

    @When("User Open kaynaklar on randevu")
    public void user_Open_Kaynakalr_randevu() {
        RandevusenaryolarıPage.openrandevukaynaklarDropdsown();
    }

    @When("User clicks Accept button")
    public void user_clicks_accept_button() {
        RandevusenaryolarıPage.clickAcceptButton();

    }

    @When("User clicks calendar Open button")
    public void user_clicks_calender_button() {
        RandevusenaryolarıPage.clickcalendarOpenButton();

    }

    @When("User clicks today")
    public void user_clicks_click_today_button() {
        RandevusenaryolarıPage.clickToday();

    }
    @And("User selects appointment date {string}")
    public void userSelectsAppointmentDate(String dateText) {
        RandevusenaryolarıPage.selectDateFromText(dateText);
    }


    @When("User clicks an empty appointment slot")
    public void userClicksAnEmptyAppointmentSlot() {
        RandevusenaryolarıPage.clickEmptySlot();
    }

    @When("User searches patient {string}")
    public void userSearchesPatient(String name) {
        RandevusenaryolarıPage.searchPatient(name);
    }

    @And("User selects patient {string}")
    public void userSelectsPatient(String name) {
        RandevusenaryolarıPage.selectPatientByName(name);
    }
    @When("User opens secondary source dropdown")
    public void userOpensSecondarySourceDropdown() {
        RandevusenaryolarıPage.openSecondarySourceDropdown();
    }

    @And("User selects secondary source {string}")
    public void userSelectsSecondarySource(String option) {
        RandevusenaryolarıPage.selectSecondarySource(option);
    }


    @When("User opens service items dropdown")
    public void userOpensServiceItemsDropdown() {
        RandevusenaryolarıPage.openServiceItemsDropdown();
    }


    @And("User clicks Save button Randevu")
    public void user_clicks_save_button_randevu() {
        RandevusenaryolarıPage.clickSaveButtonRandevu();
    }

    @And("User selects service item {string}")
    public void userSelectsServiceItem(String item) {
        RandevusenaryolarıPage.selectServiceItem(item);
    }


    @And("User opens appointment for {string} at {string}")
    public void userOpensAppointmentForAt(String patientName, String timeRange) {
        RandevusenaryolarıPage.clickAppointmentCard(patientName, timeRange);
    }

    @And("User clicks check-in button")
    public void userClicksCheckinButton() {
        RandevusenaryolarıPage.clickCheckInButton();
    }

    @And("User clicks admission button")
    public void userClicksAdmissionButton() {
        RandevusenaryolarıPage.clickAdmissionButton();
    }

    @When("User opens Kurum dropdown")
    public void user_opens_kurum_dropdown() {
        RandevusenaryolarıPage.openKurumDropdown();
    }

    @When("User selects Kurum {string}")
    public void user_selects_kurum(String kurum) {
        RandevusenaryolarıPage.selectKurum(kurum);
    }

    @When("User opens Etiket dropdown")
    public void user_opens_etiket_dropdown() {
        RandevusenaryolarıPage.openEtiketDropdown();
    }

    @When("User selects Etiket {string}")
    public void user_selects_etiket(String etiket) {
        RandevusenaryolarıPage.selectEtiket(etiket);
    }

    @When("User clicks Edit button")
    public void userClicksEditButton() {
        RandevusenaryolarıPage.clickEditButton();
    }

    @When("User clicks Delete button check in")
    public void userClicksDeleteButtonCheckin() {
        RandevusenaryolarıPage.clickDeleteButtoncheckin();
    }
    @When("User opens reject reason dropdown")
    public void user_opens_reject_reason_dropdown() {
        RandevusenaryolarıPage.openRejectReasonDropdown();
    }

    @When("User selects reject reason {string}")
    public void user_selects_reject_reason(String text) {
        RandevusenaryolarıPage.selectRejectReason(text);
    }

    @And("User clicks OK button")
    public void userClicksOKButton() {
        RandevusenaryolarıPage.clickOkButton();
    }

    @And("User clicks New Patient button")
    public void userClicksNewPatientButton() {
        RandevusenaryolarıPage.clickNewPatientButton();
    }

    @And("User clicks Etkinlik tab")
    public void userClicksEtkinlikTab() {
        RandevusenaryolarıPage.clickEtkinlikTab();
    }

    @When("User opens Repeat dropdown")
    public void userOpensRepeatDropdown() {
        RandevusenaryolarıPage.openRepeatDropdown();
    }

    @And("User selects repeat type {string}")
    public void userSelectsRepeatType(String repeatType) {
        RandevusenaryolarıPage.selectRepeatType(repeatType);
    }

    @And("User types {int} into Adet field")
    public void userTypesIntoAdetField(int count) {
        RandevusenaryolarıPage.setEndCount(count);
    }

    @And("User types description {string}")
    public void userTypesDescription(String text) {
        RandevusenaryolarıPage.writeRepeatingDescription(text);
    }

    @And("User clicks Save button in repeat")
    public void userClicksSaveButtonRepeat() {
        RandevusenaryolarıPage.clickSaveButtonRepeat();
    }

    @When("User clicks the appointment event for {string}")
    public void user_clicks_the_appointment_event_for(String timeRange) {
        RandevusenaryolarıPage.clickAppointmentEventClosing(timeRange);
    }

    @When("User clicks delete appointment button")
    public void user_clicks_delete_appointment_button() {
        RandevusenaryolarıPage.clickDeleteEventButton();
    }

    @When("User clicks All Events button")
    public void user_clicks_all_events_button() {
        RandevusenaryolarıPage.clickAllEventsButton();
    }

    @And("User presses Enter in Visit label box")
    public void userPressesEnterInVisitlableBox() {
        RandevusenaryolarıPage.pressEnterOnVisitlableBox();
    }
    @And("User clicks Hasta Kabul save button")
    public void userClicksHastaKabulSaveButton() {
        RandevusenaryolarıPage.clickButtonHastaKabul();
    }

    @When("User clicks date picker icon randevu")
    public void userClicksDatePickerIconRandevu() {
        RandevusenaryolarıPage.clickDatePickerIconrandevu();
    }

    @When("User selects date randevu {string}")
    public void userSelectsDate(String fullDateText) {
        RandevusenaryolarıPage.selectFinanceDateFromText(fullDateText);
    }
    @When("User clicks randevu today button")
    public void userClicksRandevuTodayButton() {
        RandevusenaryolarıPage.clickrandevuToday();
    }

}

