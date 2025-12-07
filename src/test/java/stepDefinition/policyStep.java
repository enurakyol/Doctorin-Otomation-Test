package stepDefinition;

import Pages.policyPage;
import io.cucumber.java.en.When;

public class policyStep
{
    @When("User clicks Poliçe menu")
    public void userClicksPoliceMenu() {
        policyPage.clickPoliceMenu();
    }
    @When("User types {string} into Service search box")
    public void userTypesServiceSearch(String text) {
        policyPage.typeServiceSearch(text);
    }

    @When("User selects {string} service item")
    public void userSelectsServiceItem(String name) {
        policyPage.selectServiceItem(name);
    }

}
