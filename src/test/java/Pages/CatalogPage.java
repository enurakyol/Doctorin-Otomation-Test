package Pages;

import org.openqa.selenium.*;

import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;



import static utility.BrowserDriver.driver;

public class CatalogPage {

    private static By catalogBox =
            By.xpath("//p[normalize-space()='Katalog']");

    static WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public static void clickCatalogBox() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(catalogBox).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    private static By drugNameTextbox = By.xpath(
            "(//div[contains(@class,'e-dialog')]//input[@type='text' and contains(@class,'e-textbox')])[1]"
    );

    public static void clickDrugNameTextbox(String name) {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(drugNameTextbox).sendKeys(name);
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    private static By categoryMultiSelect = By.xpath(
            "(//div[contains(@class,'e-dialog')]//div[contains(@class,'e-multi-select-wrapper')])[1]"
    );

    public static void clickCategoryMultiSelect() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(categoryMultiSelect).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }
    private static By servicesMenu =
            By.xpath("//a[@href='catalogue-service/procedures' and normalize-space()='Hizmetler']");



    public static void clickServicesMenu() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(servicesMenu).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.navigate().refresh();
        try { Thread.sleep(3000); } catch (Exception ignored) {}

    }


    public static boolean isOnServicesPage() {
        return driver.getCurrentUrl().contains("/catalogue-service/procedures");
    }

    private static By addNewButton =
            By.xpath("//button[normalize-space()='Yeni Ekle']");

    public static void clickAddNewButtonInService() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(addNewButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}

    }

    private static By serviceNameInput = By.xpath(
            "//label[normalize-space()='Adı']/following-sibling::span//input"
    );
    public static void typeServiceName(String name) {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(serviceNameInput).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(serviceNameInput).clear();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(serviceNameInput).sendKeys(name);
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    private static By serviceTypeCombobox = By.xpath(
            "//label[contains(normalize-space(),'Alt Tür')]" +
                    "/following-sibling::span[contains(@class,'e-ddl')]"
    );


    private static By serviceTypeDropdownIcon = By.xpath(
            "//label[contains(normalize-space(),'Alt Tür')]" +
                    "/following-sibling::span[contains(@class,'e-ddl')]" +
                    "//span[contains(@class,'e-ddl-icon')]"
    );


    private static By serviceTypeListBox = By.xpath(
            "//ul[@role='listbox' and contains(@class,'e-ul')]"
    );


    public static void openServiceTypeDropdown() {


        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(serviceTypeCombobox);
        try { Thread.sleep(200); } catch (Exception ignored) {}
        driver.findElement(serviceTypeDropdownIcon).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(serviceTypeListBox);
        try { Thread.sleep(500); } catch (Exception ignored) {}
    }


    private static By serviceTypeOption(String text) {
        return By.xpath(
                "//ul[@role='listbox' and contains(@class,'e-ul')]" +
                        "//li[@role='option' and normalize-space()='" + text + "']"
        );
    }

    public static void selectServiceType(String serviceType) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(serviceTypeOption(serviceType)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}


    }

    private static By priceInput = By.xpath("//input[contains(@class,'e-numerictextbox')]");

    public static void typePrice(String value) {
        driver.findElement(priceInput).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(priceInput).sendKeys(Keys.DELETE);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(priceInput).sendKeys(value);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By kategoriMenu = By.cssSelector(
            "a[href='catalogue-service/category-list']"
    );

    public static void clickKategoriMenu() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(kategoriMenu).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.navigate().refresh();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By actionMenuButton(String departmentName) {
        return By.xpath(
                "//tr[contains(@class,'e-row')]//p[normalize-space()='" + departmentName + "']" +
                        "/ancestor::tr//button[contains(@class,'e-dropdown-btn')]"
        );
    }

    public static void clickActionMenu(String departmentName) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(actionMenuButton(departmentName)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By addButton = By.xpath("//li[@role='menuitem']//span[contains(@class,'e-plus')]/parent::li");

    public static void clickAddButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(addButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    private static By ustGrubuDropdown = By.xpath(
            "//label[contains(normalize-space(),'Üst Grubu')]" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );

    private static By ustGrubuOption(String text) {
        return By.xpath(
                "//ul[@role='listbox' and contains(@class,'e-ul')]" +
                        "//li[@role='option' and normalize-space()='" + text + "']"
        );
    }


    public static void openUstGrubuDropdown() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        driver.findElement(ustGrubuDropdown).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }

    public static void selectUstGrubu(String ustGrubuName) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(ustGrubuOption(ustGrubuName)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }




}
