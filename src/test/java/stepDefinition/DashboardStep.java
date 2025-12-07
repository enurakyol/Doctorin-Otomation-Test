package stepDefinition;

import Pages.DashboardPage;
import io.cucumber.java.en.When;

public class DashboardStep {

    @When("User clicks Medical Procedures box")
    public void userClicksMedicalProceduresBox() {
        DashboardPage.clickMedicalProcedures();
    }


}
