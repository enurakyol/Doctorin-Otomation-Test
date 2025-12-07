package Pages;

import org.openqa.selenium.By;

import static utility.BrowserDriver.driver;

public class policyPage {
    private static By policeMenu = By.cssSelector("a[href='policy-service/treatment-plan-packages']");

    public static void clickPoliceMenu() {
        driver.findElement(policeMenu).click();
    }

    private static By serviceSearchInput = By.xpath(
            "//input[@placeholder='Servis Öğesi Ara']"
    );


    private static By serviceItem(String name) {
        return By.xpath("//p[@role='option' or @class][normalize-space()='" + name + "']");
    }

    public static void typeServiceSearch(String text) {
       driver.findElement(serviceSearchInput).sendKeys(text);

        try { Thread.sleep(400); } catch (Exception ignored) {}
    }

    public static void selectServiceItem(String name) {
       driver.findElement(serviceItem(name)).click();
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }

}
