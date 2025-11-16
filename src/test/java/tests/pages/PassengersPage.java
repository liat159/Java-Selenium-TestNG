package tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PassengersPage {

    WebDriver driver;
    WebDriverWait wait;

    public PassengersPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By header = By.cssSelector("span[data-hrl-bo='traveler_info_0']");

    public boolean isPageOpened() {
        return wait.until(driver -> {
            var el = driver.findElement(header);
            return el.isDisplayed() ? el : null;
        }) != null;
    }
}

