package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utility.BrowserDriver;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

import static Pages.LoginPage.getwait;


public class RandevusenaryolarıPage extends BrowserDriver {

    private static By filterButton = By.xpath(
            "//button[.//span[contains(@class,'e-filter')] and normalize-space()='Filtrele']"
    );


    public static void clickFilterButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(filterButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By subeDropdown = By.xpath(
            "//p[normalize-space()='Şube']/following::span[contains(@class,'e-ddl')][1]"
    );

    public static void opensubeDropdsown() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(subeDropdown).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By randevudepartmanDropdown = By.xpath(
            "//p[normalize-space()='Departmanlar']/following::span[contains(@class,'e-ddl')][1]"
    );

    public static void openrandevudepartmanDropdsown() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(randevudepartmanDropdown).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By kaynaklarMultiSelect = By.xpath(
            "//p[normalize-space()='Kaynaklar']/following::div[contains(@class,'e-multiselect')][1]"
    );
    private static By kaynaklarClearAll = By.xpath(
            "//span[@class='e-clear-icon' and @aria-label='clear']"
    );


    public static void openrandevukaynaklarDropdsown() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(kaynaklarMultiSelect).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(kaynaklarClearAll).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(kaynaklarMultiSelect).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By acceptButton = By.xpath("//button[@data-testid='accept-button']");


    public static void clickAcceptButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(acceptButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By calendarOpenButton = By.xpath(
            "//div[@id='DateRange']//button"
    );

    public static void clickcalendarOpenButton() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(calendarOpenButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By todayButton = By.xpath(
            "//button[contains(@class,'e-today')]"
    );

    public static void clickToday() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(todayButton).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }
    private static By calendarHeaderTitle = By.xpath("//div[contains(@class,'e-day') and contains(@class,'e-title')]");

    private static By calendarYearHeader = By.xpath(
            "//div[contains(@class,'e-header') and contains(@class,'e-year')]//div[contains(@class,'e-title')]"
    );

    private static By yearCell(String year) {
        return By.xpath("//td[contains(@class,'e-cell')]//span[@class='e-day' and text()='" + year + "']");
    }

    private static By monthCell(String monthShort) {
        return By.xpath("//td[contains(@class,'e-cell')]//span[@class='e-day' and text()='" + monthShort + "']");
    }

    private static By dayCell(String day) {
        return By.xpath("//td[contains(@class,'e-cell')]//span[@class='e-day' and normalize-space()='" + day + "']");
    }
    public static void selectDateFromText(String dateText) {

        String[] parts = dateText.trim().split("\\s+");
        String day = parts[0];
        String monthShort = parts[1];
        String year = parts[2];

        selectDate(day, monthShort, year);
    }

    public static void selectDate(String day, String monthShort, String year) {

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(calendarHeaderTitle).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(calendarYearHeader).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(yearCell(year)).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(monthCell(monthShort)).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(dayCell(day)).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By emptySlot = By.xpath(
            "//td[contains(@class,'e-work-cells') and not(contains(@class,'e-appointment'))]"
    );

    public static void clickEmptySlot() {

        try { Thread.sleep(2000); } catch (Exception ignored) {}

        driver.findElement(emptySlot).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By patientSearchInput = By.xpath(
            "//input[@data-testid='appointment-patient-search']"
    );

    private static By patientSearchButton = By.xpath(
            "//button[@type='submit' and normalize-space()='Ara']"
    );

    public static void searchPatient(String name) {
        driver.findElement(patientSearchInput).sendKeys(name);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(patientSearchButton).click();
    }


    private static By patientByName(String name) {
        return By.xpath(
                "//p[@data-testid and contains(@data-testid,'patient-name')" +
                        " and normalize-space()='" + name + "']"
        );
    }


    public static void selectPatientByName(String name) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(patientByName(name)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By secondarySourceDropdown = By.xpath(
            "//label[normalize-space()='İkincil Kaynak']" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );


    private static By dropdownOption(String text) {
        return By.xpath(
                "//ul[@role='listbox']//li[@role='option' and normalize-space()='" + text + "']"
        );
    }

    public static void openSecondarySourceDropdown() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(secondarySourceDropdown).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    public static void selectSecondarySource(String text) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(dropdownOption(text)).click();
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By serviceItemsMultiselect = By.xpath(
            "//label[normalize-space()='Servis Öğeleri']" +
                    "/following::div[contains(@class,'e-multiselect')][1]"
    );


    private static By serviceItemOption(String text) {
        return By.xpath(
                "//ul[@id='service-item_options']//li[@role='option' and normalize-space()='" + text + "']"
        );
    }

    public static void openServiceItemsDropdown() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(serviceItemsMultiselect).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void selectServiceItem(String text) {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(serviceItemOption(text)).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
}

    private static By saveButtononRandevu = By.xpath("//button[@data-testid='save-button']");

    public static void clickSaveButtonRandevu() {

        try { Thread.sleep(3000); } catch (Exception ignored) {}

        driver.findElement(saveButtononRandevu).click();

        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }




    private static By appointmentEvent(String patientName, String timeRange) {
        return By.xpath(
                "//div[@data-testid='event' " +
                        "and .//span[normalize-space()='" + patientName + "'] " +
                        "and .//span[contains(normalize-space(),'" + timeRange + "')]" +
                        "]"
        );
    }

    public static void clickAppointmentCard(String patientName, String timeRange) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By locator = appointmentEvent(patientName, timeRange);

        WebElement card = wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );

        try { Thread.sleep(3000); } catch (Exception ignored) {}


        try {
            new org.openqa.selenium.interactions.Actions(driver)
                    .doubleClick(card)
                    .perform();
        } catch (Exception ignored) {}
    }


    private static By checkInButton = By.xpath(
            "//button[@data-testid='status-button' and contains(normalize-space(),'Check')]"
    );

    public static void clickCheckInButton() {

        try { Thread.sleep(2000); } catch (Exception ignored) {}

        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 400);");

        try { Thread.sleep(2000); } catch (Exception ignored) {}

        driver.findElement(checkInButton).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By admissionButton = By.xpath("//button[@data-testid='status-button' and text()='Admission']");

    public static void clickAdmissionButton() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(admissionButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }



    private static By kurumDropdown = By.xpath(
            "//label[contains(normalize-space(),'Kurumlar')]" +
                    "/following::div[contains(@class,'e-multi-select-wrapper')][1]"
    );


    private static By kurumInput = By.xpath(
            "//label[contains(normalize-space(),'Kurumlar')]" +
                    "/following::input[contains(@class,'e-multiselect')][1]"
    );


    public static void openKurumDropdown() {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(kurumDropdown).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    public static void selectKurum(String kurumName) {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(kurumInput).sendKeys(kurumName);
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    private static By etiketDropdown = By.xpath(
            "//label[contains(normalize-space(),'Etiketler')]" +
                    "/following::div[contains(@class,'e-multi-select-wrapper')][1]"
    );



    public static void openEtiketDropdown() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(etiketDropdown).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    private static By etiketInput = By.xpath(
            "//label[contains(normalize-space(),'Etiket')]" +
                    "/following::input[contains(@class,'e-multiselect')][1]"
    );

    public static void selectEtiket(String etiket) {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(etiketInput).sendKeys(etiket);
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    private static By editButton = By.xpath(
            "//button[.//i[contains(@class,'e-edit')]]"
    );



    public static void clickEditButton() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(editButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }
    private static By deleteButtoncheckin = By.xpath(
            "//button[.//span[contains(@class,'e-trash')]]"
    );

    public static void clickDeleteButtoncheckin() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(deleteButtoncheckin).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    private static By rejectReasonDropdown = By.xpath(
            "//input[@id='reject-reason']/parent::span[contains(@class,'e-ddl')]"
    );


    private static By rejectReasonOption(String text) {
        return By.xpath(
                "//ul[@id='reject-reason_options' and @role='listbox']" +
                        "//li[@role='option' and normalize-space()='" + text + "']"
        );
    }


    public static void openRejectReasonDropdown() {
        driver.findElement(rejectReasonDropdown).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}  }


    public static void selectRejectReason(String reason) {
    try { Thread.sleep(3000); } catch (Exception ignored) {}
    driver.findElement(rejectReasonOption(reason)).click();
    }



    private static By okButton = By.id("okay-button");

    public static void clickOkButton() {
       driver.findElement(okButton).click();
       try { Thread.sleep(3000); } catch (Exception ignored) {}      }




    private static By newPatientButton = By.xpath("//button[@data-testid='new-patient-button']");

    public static void clickNewPatientButton() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(newPatientButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    private static By etkinlikTab = By.xpath(
            "//div[@role='tab' and .//div[normalize-space()='Etkinlik']]"
    );

    public static void clickEtkinlikTab() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(etkinlikTab).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    private static By repeatDropdown = By.xpath(
            "//label[contains(normalize-space(),'Tekrar')]" +
                    "/following::span[contains(@class,'e-ddl')][1]"
    );


    private static By repeatOption(String text) {
        return By.xpath(
                "//ul[@role='listbox' and @id='repeat-type_options']" +
                        "//li[@role='option' and " +
                        "(normalize-space()='" + text + "' or @data-value='" + text + "')]"
        );
    }


    public static void openRepeatDropdown() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
       driver.findElement(repeatDropdown).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    public static void selectRepeatType(String repeatText) {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
       driver.findElement(repeatOption(repeatText)).click();
       try { Thread.sleep(3000); } catch (Exception ignored) {}
    }



    private static By endCountInput = By.xpath(
            "//label[contains(normalize-space(),'Adet')]" +
                    "/following::input[@id='end-count'][1]"
    );

    public static void setEndCount(int count) {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(endCountInput).sendKeys(Integer.toString(count));
    }


    private static By repeatingDescriptionInput = By.id("repeating-description");


    public static void writeRepeatingDescription(String text) {
        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(repeatingDescriptionInput).sendKeys(text);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }



    private static By closeDatesSaveButton = By.xpath(
            "//div[contains(@class,'e-dialog') " +
                    "and .//div[@class='e-dlg-header' and normalize-space()='Kapama Tarihleri']]" +
                    "//button[contains(@class,'e-btn') and normalize-space()='Kaydet']"
    );


    public static void clickSaveButtonRepeat() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(closeDatesSaveButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    private static By appointmentEventClosing(String timeRange) {
        return By.xpath(
                "//div[@data-testid='event-closing' and " +
                        ".//span[contains(normalize-space(),'" + timeRange + "')]" +
                        "]"
        );
    }

    public static void clickAppointmentEventClosing(String timeRange) {

        try { Thread.sleep(2000); } catch (Exception ignored) {}

        driver.findElement(appointmentEventClosing(timeRange)).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By deleteEventButton = By.xpath("//button[@data-testid='closing-event-delete-button']");

    public static void clickDeleteEventButton() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(deleteEventButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }

    private static By allEventsButton = By.xpath("//span[@class='e-label' and normalize-space()='Tüm Etkinlikler']");

    public static void clickAllEventsButton() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(allEventsButton).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    public static void pressEnterOnVisitlableBox() {

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(etiketInput).sendKeys(Keys.ENTER);
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    private static By saveButtonhastakabul = By.xpath("//button[@type='submit' and normalize-space()='Kaydet']");

    public static void clickButtonHastaKabul() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
       driver.findElement(saveButtonhastakabul).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}
    }


    private static By datePickerrandevu = By.xpath(
            "//label[normalize-space()='Tarih']/following-sibling::span//span[contains(@class,'e-date-icon')]"
    );


    public static void clickDatePickerIconrandevu() {
        try { Thread.sleep(3000); } catch (Exception ignored) {}
        driver.findElement(datePickerrandevu).click();
        try { Thread.sleep(3000); } catch (Exception ignored) {}


    }



    private static By financeDatePickerIcon = By.xpath(
            "//label[normalize-space()='Tarih']/following-sibling::span//span[contains(@class,'e-date-icon')]"
    );


    private static By financeCalendarHeaderTitle = By.xpath(
            "//div[@id='appointment-date_popup']//div[contains(@class,'e-day') and contains(@class,'e-title')]"
    );


    private static By financeCalendarYearHeader = By.xpath(
            "//div[@id='appointment-date_popup']//div[contains(@class,'e-header') and contains(@class,'e-year')]//div[contains(@class,'e-title')]"
    );


    private static By financeYearCell(String year) {
        return By.xpath(
                "//div[@id='appointment-date_popup']//td[contains(@class,'e-cell')]//span[@class='e-day' and text()='" + year + "']"
        );
    }


    private static By financeMonthCell(String monthShort) {
        return By.xpath(
                "//div[@id='appointment-date_popup']//td[contains(@class,'e-cell')]//span[@class='e-day' and text()='" + monthShort + "']"
        );
    }


    private static By financeDayCell(String day) {
        return By.xpath(
                "//div[@id='appointment-date_popup']//td[contains(@class,'e-cell')]//span[@class='e-day' and normalize-space()='" + day + "']"
        );
    }






    public static void selectFinanceDateFromText(String dateText) {
        String[] parts = dateText.trim().split("\\s+");
        String day = parts[0];
        String monthShort = parts[1];
        String year = parts[2];

        selectFinanceDate(day, monthShort, year);
    }


    public static void selectFinanceDate(String day, String monthShort, String year) {

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(financeCalendarHeaderTitle).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(financeCalendarYearHeader).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(financeYearCell(year)).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(financeMonthCell(monthShort)).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        driver.findElement(financeDayCell(day)).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


    private static By financeRandevuButton = By.xpath(
            "//div[@id='appointment-date_popup']//button[contains(@class,'e-today')]"
    );

    public static void clickrandevuToday() {

        try { Thread.sleep(2000); } catch (Exception ignored) {}

        driver.findElement(financeRandevuButton).click();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }


}

