package stepDefinition;

import Pages.CatalogPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.Assert.assertTrue;

public class CategoryStep
{
    @When("User clicks Catalog box")
    public void userClicksCatalogBox() {
        CatalogPage.clickCatalogBox();
    }

    @When("User types {string} into textbox")
    public void userTypesIntoTextbox(String name) {
        CatalogPage.clickDrugNameTextbox(name);
    }

    @When("User opens Category Types dropdown")
    public void userOpensCategoryTypesDropdown() {
        CatalogPage.clickCategoryMultiSelect();
    }

    @When("User clicks Services menu")
    public void userClicksServicesMenu() {
        CatalogPage.clickServicesMenu();
    }

    @Then("User should be on Services page")
    public void userShouldBeOnServicesPage() {
        CatalogPage.isOnServicesPage();
    }

    @When("User clicks Add New button in service")
    public void userClicksAddNewButtoninService() {
        CatalogPage.clickAddNewButtonInService();
    }

    @When("User types service name {string}")
    public void userTypesServiceName(String name) {
        CatalogPage.typeServiceName(name);
    }

    @When("User opens Service Type dropdown")
    public void userOpensServiceTypeDropdown() {
        CatalogPage.openServiceTypeDropdown();
    }

    @And("User selects {string} from Service Type")
    public void userSelectsFromServiceType(String serviceType) {
        CatalogPage.selectServiceType(serviceType);
    }



    @When("User types service price {string}")
    public void userTypesServicePrice(String price) {
        CatalogPage.typePrice(price);
    }

    @When("User clicks Kategori menu")
    public void userClicksKategoriMenu() {
        CatalogPage.clickKategoriMenu();
    }

    @When("User opens action menu for department {string}")
    public void userOpensActionMenuForDepartment(String dept) {
        CatalogPage.clickActionMenu(dept);
    }

    @When("User clicks Add button")
    public void userClicksAddButton() {
        CatalogPage.clickAddButton();
    }


    @When("User opens Ust Grubu dropdown")
    public void userOpensUstGrubuDropdown() {
        CatalogPage.openUstGrubuDropdown();
    }

    @When("User selects {string} as Ust Grubu")
    public void userSelectsAsUstGrubu(String name) {
        CatalogPage.selectUstGrubu(name);
    }


}
