package q8Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class SubscriptionPage {

    WebDriver driver;

    // Locators
    private By planTitles = By.cssSelector(".plan-title");
    private By planPrices = By.cssSelector(".price");

    public SubscriptionPage(WebDriver driver) {
        this.driver = driver;
    }

    // Methods

    public void open() {
        driver.get("https://subscribe.stctv.com/");
    }

    public void selectCountry(String code) {
        driver.findElement(By.cssSelector("a[data-country='" + code + "']")).click();
    }

    public List<WebElement> getPlanTitles() {
        return driver.findElements(planTitles);
    }

    public List<WebElement> getPlanPrices() {
        return driver.findElements(planPrices);
    }
}
