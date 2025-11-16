package tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Explicit wait
    }

    // Locators
    private By firstTimeBtn = By.cssSelector("button[data-hrl-bo='purchase-for-new-customer']");
    private By continentEurope = By.xpath("//div[contains(@class,'jss') and normalize-space()='אירופה']");
    private By nextDatesBtn = By.cssSelector("button[data-hrl-bo='wizard-next-button']");

    // Click on "לרכישה בפעם הראשונה"
    public void clickFirstTimePurchase() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(firstTimeBtn));
        button.click();
    }

    // Select Europe continent
    public void selectContinentEurope() {
        WebElement label = wait.until(ExpectedConditions.elementToBeClickable(continentEurope));
        label.click();
    }

    // Click "הלאה לבחירת תאריכי הנסיעה"
    public void clickNextDates() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(nextDatesBtn));
        button.click();
    }
}
