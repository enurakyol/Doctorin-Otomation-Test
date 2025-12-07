package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;

import static Pages.LoginPage.*;

public class LoginStep {

    @Given("User is on the login page")
    public void user_is_on_the_login_page() {
        openLoginPage();
    }

    @When("User clicks the change button")
    public void user_clicks_the_change_button() {
        clickChangeButton();
    }

    @When("User types {string} into the tenant input box")
    public void user_types_into_the_tenant_input_box(String clinicName) {
        typeTenantName(clinicName);
    }

    @When("User clicks Save button")
    public void user_clicks_save_button() {
        clickSaveButton();
    }

    @When("User types {string} into the user name input box")
    public void user_types_into_the_username_input_box(String username) {
        typeUserName(username);
    }

    @When("User types {string} into the password input box")
    public void user_types_into_the_password_input_box(String password) {
        typePassword(password);
    }

    @When("User clicks Login button")
    public void user_clicks_login_button() {
        clickloginButton();
    }

    @And("User logs in successfully")
    public void user_logs_in_successfully() {


        clickChangeButton();
        typeTenantName("Hacettepe");
        clickSaveButton();


        typeUserName("Test");
        typePassword("Test123*");
        clickloginButton();
    }
}
