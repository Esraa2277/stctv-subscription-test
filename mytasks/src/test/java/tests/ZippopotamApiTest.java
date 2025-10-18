package tests;

import base.ApiClient;
import data.DataProviders;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ZippopotamApiTest {

    ApiClient apiClient = new ApiClient();

    @Test(dataProvider = "validPostalCodeData", dataProviderClass = DataProviders.class)
    public void testValidPostalCode(String country, String postalCode, String expectedPlace, String expectedState) {
        Response response = apiClient.getPostalCodeInfo(country, postalCode);
        Assert.assertEquals(response.getStatusCode(), 200);

        String placeName = response.jsonPath().getString("places[0].'place name'");
        String state = response.jsonPath().getString("places[0].state");

        Assert.assertEquals(placeName, expectedPlace);
        Assert.assertEquals(state, expectedState);
    }

    @Test(dataProvider = "invalidPostalCodeData", dataProviderClass = DataProviders.class)
    public void testInvalidPostalCode(String country, String postalCode) {
        Response response = apiClient.getPostalCodeInfo(country, postalCode);
        Assert.assertEquals(response.getStatusCode(), 404);
    }

    @Test(dataProvider = "invalidCountryCodeData", dataProviderClass = DataProviders.class)
    public void testInvalidCountryCode(String country, String postalCode) {
        Response response = apiClient.getPostalCodeInfo(country, postalCode);
        Assert.assertEquals(response.getStatusCode(), 500); // matches real API behavior
    }
    
    
    @Test(dataProvider = "multiplePlaces", dataProviderClass = DataProviders.class)
    public void testMultiplePlaces(String country, String postalCode, int expectedPlacesCount) {
        Response response = apiClient.getPostalCodeInfo(country, postalCode);
        int actualPlacesCount = response.jsonPath().getList("places").size();
        Assert.assertEquals(actualPlacesCount, expectedPlacesCount);
    }
    

    
    @Test(dataProvider = "validPostalCodesWithCoordinates", dataProviderClass = data.DataProviders.class)
    public void testCoordinates(String country, String postalCode, String expectedLongitude, String expectedLatitude) {
        Response response = apiClient.getPostalCodeInfo(country, postalCode);
        Assert.assertEquals(response.getStatusCode(), 200);
        String longitude = response.jsonPath().getString("places[0].longitude");
        String latitude = response.jsonPath().getString("places[0].latitude");
        Assert.assertEquals(longitude, expectedLongitude);
        Assert.assertEquals(latitude, expectedLatitude);
    }
    @Test(dataProvider = "validPostalCodesForHeader", dataProviderClass = DataProviders.class)
    public void testResponseHeaders(String country, String postalCode) {
        Response response = apiClient.getPostalCodeInfo(country, postalCode);
        Assert.assertEquals(response.getHeader("Content-Type"), "application/json");
    }
    
   
}
