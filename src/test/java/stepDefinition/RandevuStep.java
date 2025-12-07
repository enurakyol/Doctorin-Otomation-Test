package stepDefinition;

import Pages.PatientAdmissionPage;
import Pages.RandevuPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;

public class RandevuStep {

    @When("User clicks Randevu button")
    public void user_clicks_randevu_button() {
        RandevuPage.clickAppointmentButton();
    }

    @When("User clicks Tanımlar button")
    public void user_clicks_tanimlar_button() {
        RandevuPage.clickTanimlarButton();
    }

    @When("User opens Tip dropdown")
    public void user_opens_tip_dropdown() {
        RandevuPage.openTypeDropdown();
    }



    @When("User clicks Kurallar button")
    public void user_clicks_kurallar_button() {
        RandevuPage.clickRulesMenu();
    }

    @When("User opens Appointment Rule Type dropdown")
    public void user_opens_appointment_rule_type_dropdown() {
        RandevuPage.openRuleTypeDropdown();
    }

    @And("User selects {string} as Appointment Rule Type")
    public void user_selects_as_appointment_rule_type(String type) {
        RandevuPage.selectRuleType(type);
    }

    @When("User opens Rule Gender dropdown")
    public void user_opens_rule_gender_dropdown() {
        RandevuPage.openRuleGenderDropdown();
    }

    @And("User selects {string} as Rule Gender")
    public void user_selects_as_rule_gender(String gender) {
        RandevuPage.selectRuleGender(gender);
    }

    @And("User types {string} into Rule Description text box")
    public void user_types_into_rule_description_text_box(String text) {
        RandevuPage.typeRuleDescription(text);
    }
    @When("User clicks Kaynaklar button")
    public void user_clicks_kaynaklar_button() {
        RandevuPage.clickResourcesMenu();
    }

    @When("User types {string} into Resources search box")
    public void user_types_into_resources_search_box(String text) {
        RandevuPage.typeIntoResourcesSearchBox(text);
    }

    @When("User clicks Edit button in kaynaklar")
    public void user_clicks_edit_button_kaynaklar() {
        RandevuPage.clickEditButtonkaynaklar();
    }

    @When("User clicks checkbox")
    public void user_clicks_checkbox() {
        RandevuPage.clickCheckbox();
    }

    @When("User increases Kontrol Muayenesi numeric value")
    public void user_increases_kontrol_muayenesi_numeric_value() {
        RandevuPage.clickKontrolMuayenesiArtikDegerSpinUp();
    }

    @When("User opens multiselect for Kontrol Muayenesi")
    public void user_opens_multiselect_for_kontrol_muayenesi() {
        RandevuPage.openKontrolMuayenesiMultiSelect();
    }

    @When("User selects all options in multiselect")
    public void user_selects_all_options_in_multiselect() {
        RandevuPage.clickMultiSelectSelectAll();
    }
    @When("User clicks Çalışma Takvimi tab")
    public void user_clicks_calisma_takvimi_tab() {
        RandevuPage.clickCalismaTakvimiTab();
    }

    @When("User clicks work calendar cell")
    public void user_clicks_work_calendar_cell() {
        RandevuPage.clickWorkCalendarCell();
    }

    @When("User opens end time dropdown on work schedule")
    public void user_opens_end_time_dropdown_on_work_schedule() {
        RandevuPage.openEndTimeDropdown();
    }

    @When("User selects {string} as work end time")
    public void user_selects_as_work_end_time(String time) {
        RandevuPage.selectEndTime(time);
    }

    @When("User opens facility dropdown on work schedule")
    public void user_opens_facility_dropdown_on_work_schedule() {
        RandevuPage.openFacilityDropdown();
    }

    @When("User selects {string} as work facility")
    public void user_selects_as_work_facility(String facility) {
        RandevuPage.selectFacility(facility);
    }

    @When("User clicks Mesailer tab")
    public void user_clicks_mesailer_tab() {
        RandevuPage.clickMesailerTab();
    }

    @And("User selects start time {string}")
    public void user_selects_start_time(String time) {
        RandevuPage.openStartTimeDropdown();
        RandevuPage.selectStartTime(time);
    }

    @When("User clicks Izinler tab")
    public void user_clicks_izinler_tab() {
        RandevuPage.clickIzinlerTab();
    }

    @When("User clicks Servis Ogeleri tab")
    public void user_clicks_servis_ogeleri_tab() {
        RandevuPage.clickServisOgeleriTab();
    }

    @When("User opens Servis Ogesi dropdown")
    public void user_opens_servis_ogesi_dropdown() {
        RandevuPage.openServisOgesiDropdown();
    }
    @When("User opens Randevu Tipi dropdown")
    public void user_opens_randevu_tipi_dropdown() {
        RandevuPage.openRandevuTipiDropdown();
    }

    @When("User clicks Not tab")
    public void user_clicks_not_tab() {
        RandevuPage.clickNotTab();
    }

    @When("User opens Not Tipi dropdown")
    public void user_opens_not_tipi_dropdown() {
        RandevuPage.openNoteTypeDropdown();
    }

    @When("User selects {string} as Not Tipi")
    public void user_selects_as_not_tipi(String type) {
        RandevuPage.selectNoteType(type);
    }

    @When("User types {string} into note field")
    public void user_types_into_note_field(String text) {
        RandevuPage.typeNote(text);
    }

    @When("User clicks Raporlar button")
    public void user_clicks_raporlar_button() {
        RandevuPage.clickRaporlarMenu();
    }

    @When("User opens Durum multiselect")
    public void user_opens_durum_multiselect() {
        RandevuPage.openDurumMultiselect();
    }

    @When("User selects {string} status checkbox")
    public void user_selects_status_checkbox(String statusName) {
        RandevuPage.clickStatusCheckbox(statusName);
    }


    @When("User clicks Özet Raporu button")
    public void user_clicks_raporu_button() {
        RandevuPage.clickOzetRaporuButton();
    }


    @When("User types {string} in search box")
    public void user_types_in_search_box(String text) {
        RandevuPage.typeSearchText(text);
    }



}
