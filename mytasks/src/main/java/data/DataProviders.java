package data;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "validPostalCodeData")
    public static Object[][] validPostalCodeData() {
        return new Object[][]{
                {"us", "90210", "Beverly Hills", "California"}
        };
    }

    @DataProvider(name = "invalidPostalCodeData")
    public static Object[][] invalidPostalCodeData() {
        return new Object[][]{
                {"us", "00000"}
        };
    }

    @DataProvider(name = "invalidCountryCodeData")
    public static Object[][] invalidCountryCodeData() {
        return new Object[][]{
                {"xx", "90210"}
        };
    }
    
    @DataProvider(name = "multiplePlaces")
    public static Object[][] multiplePlaces() {
        return new Object[][]{
            {"VA", "00120", 2}  // replace 12345 with a postal code that actually has 2 places
        };
    }
   

    // =========================
    // Coordinates (longitude/latitude)
    // =========================
    @DataProvider(name = "validPostalCodesWithCoordinates")
    public static Object[][] validPostalCodesWithCoordinates() {
        return new Object[][]{
                {"us", "90210", "-118.4065", "34.0901"}
        };
    }
    
    @DataProvider(name = "validPostalCodesForHeader")
    public static Object[][] validPostalCodesForHeader() {
        return new Object[][]{
            {"us", "90210"}
        };
    }
}