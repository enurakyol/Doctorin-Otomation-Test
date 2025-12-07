package stepDefinition;

import Pages.PatientAdmissionPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PatientAdmissionStep {
    @When("User clicks Hasta Kabul menu")
    public void userClicksHastaKabulMenu() {
        PatientAdmissionPage.clickHastaKabul();
    }

    @When("User clicks Tanimlar menu")
    public void userClicksTanimlarMenu() {
        PatientAdmissionPage.clickTanimlarMenu();
    }

    @When("User opens Sistem Turu dropdown")
    public void userOpensSistemTuruDropdown() {
        PatientAdmissionPage.openSystemTypeDropdown();
    }

    @And("User selects {string} as Sistem Turu")
    public void userSelectsAsSistemTuru(String type) {
        PatientAdmissionPage.selectSystemType(type);
    }
    @When("User clicks Etiketler menu")
    public void userClicksEtiketlerMenu() {
        PatientAdmissionPage.clickEtiketlerMenu();
    }

    @When("User types {string} into Baslik")
    public void userTypesIntoBaslik(String text) {
        PatientAdmissionPage.typeBaslik(text);
    }

    @When("User opens Renk dropdown")
    public void userOpensRenkDropdown() {
        PatientAdmissionPage.openRenkDropdown();
    }

    @When("User selects {string} color option")
    public void userSelectsColorOption(String colorValue) {
        PatientAdmissionPage.selectRenk(colorValue);
    }

    @When("User types {string} into Aciklama text box")
    public void userTypesIntoAciklamaTextBox(String text) {
        PatientAdmissionPage.typeAciklama(text);
    }
    @When("User types {string} into Baslik textbox")
    public void userTypesIntoBaslikTextbox(String text) {
        PatientAdmissionPage.typeBasliktextbox(text);
    }

    @When("User clicks Otomatik Servis Ogesi Kurallari menu")
    public void userClicksOtomatikServisOgesiKurallariMenu() {
        PatientAdmissionPage.clickAutoServiceRuleMenu();
    }

    @When("User opens Hizmet Ogesi dropdown")
    public void userOpensHizmetOgesiDropdown() {
        PatientAdmissionPage.openHizmetOgesiDropdown();
    }

    @When("User selects {string} as Hizmet Ogesi")
    public void userSelectsAsHizmetOgesi(String hizmetAdi) {
        PatientAdmissionPage.selectHizmetOgesi(hizmetAdi);
    }

    @When("User opens Departman dropdown")
    public void userOpensDepartmanDropdown() {
        PatientAdmissionPage.openDepartmanDropdown();
    }

    @When("User opens Departmanlar dropdown")
    public void userOpensDepartmanlarDropdown() {
        PatientAdmissionPage.openDepartmanlarDropdown();
    }

    @When("User selects {string} as Departman")
    public void userSelectsAsDepartman(String dep) {
        PatientAdmissionPage.selectDepartman(dep);
    }

    @When("User opens Doctor dropdown")
    public void user_opens_doctor_dropdown() {
        PatientAdmissionPage.openDoctorDropdown();
    }

    @When("User selects doctor {string}")
    public void user_selects_doctor(String doctorName) {
        PatientAdmissionPage.selectDoctor(doctorName);
    }

    @When("User clicks Visit List menu")
    public void userClicksVisitListMenu() {
        PatientAdmissionPage.clickVisitListMenu();
    }

    @When("User types {string} into Visit search box")
    public void userTypesIntoVisitSearchBox(String text) {
        PatientAdmissionPage.typeIntoVisitSearchBox(text);
    }


    @When("User clicks Visit Detail button")
    public void userClicksVisitDetailButton() {
        PatientAdmissionPage.clickVisitDetailButton();
    }
    @And("User presses Enter in Visit search box")
    public void userPressesEnterInVisitSearchBox() {
        PatientAdmissionPage.pressEnterOnVisitSearchBox();
    }


    @When("User clicks patient search menu")
    public void userClicksPatientSearchMenu() {
        PatientAdmissionPage.clickPatientSearchMenu();
    }

    @When("User opens Etiketler multiselect")
    public void userOpensEtiketlerMultiselect() {
        PatientAdmissionPage.openEtiketlerMultiSelect();
    }

    @And("User selects {string} label from Etiketler")
    public void userSelectsLabelFromEtiketler(String label) {
        PatientAdmissionPage.selectEtiket(label);
    }

    @When("User types kimlik number {string}")
    public void userTypesKimlikNumber(String number) {
        PatientAdmissionPage.typeKimlikNumarasi(number);
    }

    @When("User types {string} into Ad text box")
    public void userTypesIntoAdTextBox(String ad) {
        PatientAdmissionPage.typeAd(ad);
    }

    @When("User types {string} into Soyad text box")
    public void userTypesIntoSoyadTextBox(String soyad) {
        PatientAdmissionPage.typeSoyad(soyad);
    }

    @When("User types {string} into Dogum Tarihi text box")
    public void userTypesIntoDogumTarihiTextBox(String date) {
        PatientAdmissionPage.typeDogumTarihi(date);
    }

    @When("User types {string} into Cep Telefonu text box")
    public void userTypesIntoCepTelefonu(String tel) {
        PatientAdmissionPage.typeCepTelefonu(tel);
    }
    @When("User opens Cinsiyet dropdown")
    public void userOpensCinsiyetDropdown() {
        PatientAdmissionPage.openCinsiyetDropdown();
    }

    @When("User selects gender {string}")
    public void userSelectsGender(String gender) {
        PatientAdmissionPage.selectCinsiyet(gender);
    }

    @When("User types {string} into Eposta text box")
    public void userTypesIntoEpostaTextBox(String email) {
        PatientAdmissionPage.typeEmail(email);
    }

    @When("User opens patient Departman dropdown")
    public void userOpensPatientDepartmanDropdown() {
        PatientAdmissionPage.openPatientDepartmanDropdown();
    }

    @And("User selects patient Departman {string}")
    public void userSelectsPatientDepartman(String dep) {
        PatientAdmissionPage.selectPatientDepartman(dep);
    }

    @When("User opens patient Doctor dropdown")
    public void user_opens_patient_doctor_dropdown() {
        PatientAdmissionPage.openPatientDoctorDropdown();
    }

    @When("User selects patient doctor {string}")
    public void user_selects_patient_doctor(String name) {
        PatientAdmissionPage.selectPatientDoctor(name);
    }

    @And("User clicks Kaydet button main")
    public void user_clicks_kaydet_button_main() {
        PatientAdmissionPage.clickSaveButtonMain();
    }

    @Then("User should see dogum tarihi required message")
    public void verifyDogumTarihRequiredMessage() {
        PatientAdmissionPage.verifyDogumTarihiRequiredMessage();
    }

    @Then("User should see Lütfen geçerli bir doğum tarihi girin required message")
    public void verifyGeçersizTarihRequiredMessage() {
        PatientAdmissionPage.verifyGeçersizTarihiRequiredMessage();
    }

    @Then("User should see toast message {string}")
    public void user_should_see_toast_message(String message) {
        PatientAdmissionPage.verifyToastMessage(message);
    }




}
