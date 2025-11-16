package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import tests.pages.HomePage;
import tests.pages.DatesPage;
import tests.pages.PassengersPage;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class TravelInsuranceTest {

    WebDriver driver;
    HomePage homePage;
    DatesPage datesPage;
    PassengersPage passengersPage;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        homePage = new HomePage(driver);
        datesPage = new DatesPage(driver);
        passengersPage = new PassengersPage(driver);
    }

    @Test
    public void testTravelInsuranceFlow() {
        driver.get("https://digital.harel-group.co.il/travel-policy");

        // HomePage actions
        homePage.clickFirstTimePurchase();
        homePage.selectContinentEurope();
        homePage.clickNextDates();

        // DatesPage actions

        // --- בתוך הטסט עצמו ---
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

       // תאריך התחלה = שבוע מהיום
        LocalDate startDate = LocalDate.now().plusWeeks(1);

      // תאריך סיום = 30 ימים מהתאריך התחלה
        LocalDate endDate = startDate.plusDays(29);

       // ממירים למחרוזות
        String startDateStr = startDate.format(formatter);
        String endDateStr = endDate.format(formatter);

      // --- קריאה למתודת DatesPage ---
        datesPage.selectDates(startDateStr, endDateStr);

        int totalDays = datesPage.getTotalDays();
        Assert.assertEquals(totalDays, 30, "סה\"כ ימים לא תואם");

        // PassengersPage actions
        datesPage.clickNextPassengers();
        Assert.assertTrue(passengersPage.isPageOpened(), "דף פרטי הנוסעים לא נפתח");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
