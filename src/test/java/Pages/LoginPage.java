package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utility.BrowserDriver;

import java.time.Duration;

public class LoginPage extends BrowserDriver {

    private static By changeButton = By.id("AbpTenantSwitchLink");
    private static By tenantInput = By.id("Input_Name");

    static WebDriverWait getwait() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public static void openLoginPage() {

        driver.get("https://testapp.biklinik.com/");
    }

    public static void clickChangeButton() {
        WebElement btn = getwait().until(
                ExpectedConditions.elementToBeClickable(changeButton)
        );
        btn.click();
        try { Thread.sleep(500); } catch (Exception ignored) {}
    }

    public static void typeTenantName(String clinicName) {
        driver.findElement(tenantInput).sendKeys(clinicName);
        try { Thread.sleep(200); } catch (Exception ignored) {}
    }

    private static By saveButton = By.xpath("//button[.//span[text()='Kaydet']]");

    public static void clickSaveButton() {
        driver.findElement(saveButton).click();
        try { Thread.sleep(500); } catch (Exception ignored) {}
    }

    private static By usernameInput = By.id("LoginInput_UserNameOrEmailAddress");

    public static void typeUserName(String username) {
        driver.findElement(usernameInput).sendKeys(username);
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }

    private static By passwordInput = By.id("password-input");

    public static void typePassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }

    private static By loginButton = By.xpath("//button[@value='Login']");

    public static void clickloginButton() {
        driver.findElement(loginButton).click();
        try { Thread.sleep(500); } catch (Exception ignored) {}
    }
}
