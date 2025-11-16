package tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class DatesPage {

    WebDriver driver;
    WebDriverWait wait;

    public DatesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By departureInput = By.id("travel_start_date");
    By returnInput = By.id("travel_end_date");
    By totalDaysElement = By.cssSelector("span[data-hrl-bo='total-days']");
    By nextPassengersBtn = By.xpath("//button[@data-hrl-bo='wizard-next-button']");

    private WebElement waitAndFind(By locator) {
        return wait.until(driver -> {
            WebElement el = driver.findElement(locator);
            return (el.isDisplayed() && el.isEnabled()) ? el : null;
        });
    }

    public void selectDates(String startDate, String endDate) {
        WebElement start = waitAndFind(departureInput);
        start.click();
        start.clear();
        start.sendKeys(startDate);

        WebElement end = waitAndFind(returnInput);
        end.click();
        end.clear();
        end.sendKeys(endDate);
    }

    public int getTotalDays() {
        String text = waitAndFind(totalDaysElement).getText();
        // מחלץ רק את הספרות מתוך הטקסט
        String numberOnly = text.replaceAll("\\D+", ""); // "\\D+" = כל תו שאינו ספרה
        return Integer.parseInt(numberOnly);
    }

    public void clickNextPassengers() {
        waitAndFind(nextPassengersBtn).click();
    }
}
