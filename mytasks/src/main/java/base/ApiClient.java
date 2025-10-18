package base;

import io.restassured.RestAssured;
import io.restassured.config.SSLConfig;
import io.restassured.response.Response;

public class ApiClient {

    private static final String BASE_URL = "https://api.zippopotam.us";

    /**
     * Makes a GET request to /{country}/{postalCode} endpoint
     * SSL validation is relaxed to bypass certificate issues
     * Logs request and response for easier debugging
     */
    public Response getPostalCodeInfo(String country, String postalCode) {
        return RestAssured
                .given()
                .baseUri(BASE_URL)
                .log().all() // log request
                .config(RestAssured.config()
                        .sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation()))
                .when()
                .get("/" + country + "/" + postalCode)
                .then()
                .log().all() // log response
                .extract()
                .response();
    }
}
