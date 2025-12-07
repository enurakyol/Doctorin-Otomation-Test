package stepDefinition;

import Pages.KaynaklarPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;

public class KaynaklarStep {

    @When("User clicks Kaynaklar")
    public void userClicksKaynaklar() {
        KaynaklarPage.clickKaynaklar();
    }

    @When("User types department name {string}")
    public void userTypesDepartmentName(String name) {
        KaynaklarPage.typeName(name);
    }

    @When("User opens Branch dropdown")
    public void userOpensBranchDropdown() {
        KaynaklarPage.openBranchDropdown();
    }

    @And("User selects {string} from Branch")
    public void userSelectsFromBranch(String branchName) {
        KaynaklarPage.selectBranch(branchName);
    }

    @When("User clicks room and devices")
    public void userClicksRoomAndDevices() {
        KaynaklarPage.clicksroomanddevices();
    }

    @When("User selects {string} department in Resources page")
    public void userSelectsDepartmentInResources(String name) {
        KaynaklarPage.selectDepartment(name);
    }

    @When("User opens branch office dropdown")
    public void userOpensBranchOfficeDropdown() {
        KaynaklarPage.openBranchOfficeDropdown();
    }

    @When("User click dialog header")
    public void userClickDialogHeader() {
        KaynaklarPage.clickdialogheader();
    }

    @When("User opens Departments dropdown in room and devices")
    public void userOpensDepartmentsDropdownInRoomAndDevices() {
        KaynaklarPage.openDepartmentRoomDeviceDropdown();
    }

    @When("User opens status dropdown")
    public void userOpensStatusDropdown() {
        KaynaklarPage.clickstatusDropdown();
    }

    @When("User selects status {string}")
    public void userSelectsStatus(String status) {
        KaynaklarPage.clickstatusOption(status);
    }



}
