package Pages;

import org.openqa.selenium.By;
import utility.BrowserDriver;

public class DashboardPage extends BrowserDriver {


    private static By medicalProceduresButton =
            By.xpath("//a[@href='treatment-service/work-list']");

    public static void clickMedicalProcedures() {
        driver.findElement(medicalProceduresButton).click();
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }


    public static boolean isOnMedicalProceduresPage() {
        return driver.getCurrentUrl().contains("treatment-service/work-list");
    }


}
