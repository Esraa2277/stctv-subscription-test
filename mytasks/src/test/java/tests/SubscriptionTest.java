package tests;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import q8Pages.SubscriptionPage;

public class SubscriptionTest extends BaseTest {

    @Test
    public void verifySubscriptionPackages() throws InterruptedException {
        SubscriptionPage page = new SubscriptionPage(driver);
        page.open();

        String[] countries = {"sa", "kw", "bh"};

        for (String country : countries) {
            page.selectCountry(country);
            Thread.sleep(2000); // wait for packages to load

            System.out.println("===== Checking " + country.toUpperCase() + " =====");

            List<WebElement> titles = page.getPlanTitles();
            List<WebElement> prices = page.getPlanPrices();

            for (int i = 0; i < titles.size(); i++) {
                String name = titles.get(i).getText();
                String priceText = prices.get(i).getText();

                String price = priceText.replaceAll("[^0-9.]", "");
                String currency = priceText.replaceAll("[0-9.]", "").trim();

                System.out.println(name + " → " + price + " " + currency);

                // Basic validations
                if (country.equals("sa")) {
                    Assert.assertEquals(currency, "SAR", "Wrong currency for SA");
                } else if (country.equals("kw")) {
                    Assert.assertEquals(currency, "KWD", "Wrong currency for KW");
                } else if (country.equals("bh")) {
                    Assert.assertEquals(currency, "BHD", "Wrong currency for BH");
                }
            }
        }
    }
}
