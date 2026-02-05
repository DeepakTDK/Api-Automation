package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseTest {

    protected RequestSpecification request;
    protected Response response;
    protected static String token;
    protected static int bookingId;

    public BaseTest() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        request = RestAssured.given()
                .header("Content-Type", "application/json");
    }
}
