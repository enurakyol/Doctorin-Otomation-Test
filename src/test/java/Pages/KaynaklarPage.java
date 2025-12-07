package Pages;

import org.openqa.selenium.By;

import static utility.BrowserDriver.driver;

public class KaynaklarPage

{

    private static By kaynaklar = By.xpath("//p[normalize-space()='Kaynaklar']");;

    public static void clickKaynaklar() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(kaynaklar).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By nameInput = By.xpath(
            "//label[normalize-space()='Ad']/following-sibling::span//input"
    );

    public static void typeName(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(nameInput).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(nameInput).clear();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(nameInput).sendKeys(name);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By branchDropdown = By.xpath(
            "//label[contains(normalize-space(),'Branş')]" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );


    public static void openBranchDropdown() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(branchDropdown).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}

    }


    private static By branchOption(String text) {
        return By.xpath(
                "//ul[@role='listbox' and contains(@class,'e-ul')]" +
                        "//li[@role='option' and normalize-space()='" + text + "']"
        );
    }

    public static void selectBranch(String branchName) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
       driver.findElement(branchOption(branchName)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        }


    private static By roomdevice = By.xpath("//a[.//span[normalize-space()='Oda & Cihaz']]");


    public static void clicksroomanddevices() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(roomdevice).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.navigate().refresh();
    }

    private static By departmentOption(String name) {
        return By.xpath("//li[@role='option' and contains(@class,'e-list-item') and normalize-space()='" + name + "']");
    }

    public static void selectDepartment(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(departmentOption(name)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }
    private static By branchOfficeDropdown = By.xpath(
            "//label[contains(normalize-space(),'Şube')]/following-sibling::div//div[contains(@class,'e-multi-select-wrapper')]"
    );

    public static void openBranchOfficeDropdown() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(branchOfficeDropdown).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}

    }

    private static By dialogHeader = By.xpath("//div[contains(@id,'dialog') and contains(@class,'e-dlg-header')]");

    public static void clickdialogheader() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(dialogHeader).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }



    private static By departmentRoomDeviceDropdown = By.xpath(
            "//label[contains(@class,'e-float-text') and normalize-space()='Departmanlar']" +
                    "/ancestor::div[contains(@class,'e-multi-select-wrapper')][1]"
    );

    public static void openDepartmentRoomDeviceDropdown() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(departmentRoomDeviceDropdown).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By statusDropdown = By.xpath(
            "//label[normalize-space()='Durum']/ancestor::div[contains(@class,'e-ddl')][1]"
    );

    public static void clickstatusDropdown() {

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(statusDropdown).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By statusOption(String text) {
        return By.xpath("//ul[contains(@id,'options')]//li[normalize-space()='" + text + "']");
    }

    public static void clickstatusOption(String text) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(statusOption(text)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

}
