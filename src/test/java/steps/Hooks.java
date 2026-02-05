package steps;

import io.cucumber.java.BeforeAll;
import io.cucumber.java.AfterAll;
import io.restassured.RestAssured;
import utils.BaseTest;

public class Hooks extends BaseTest {

    @BeforeAll
    public static void setupBooking() {

        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        // Auth
        String authPayload = "{ \"username\":\"admin\", \"password\":\"password123\" }";
        token = RestAssured.given()
                .contentType("application/json")
                .body(authPayload)
                .post("/auth")
                .jsonPath().getString("token");

        // Create booking
        String bookingPayload =
                "{"
                        + "\"firstname\":\"Auto\","
                        + "\"lastname\":\"User\","
                        + "\"totalprice\":1000,"
                        + "\"depositpaid\":true,"
                        + "\"bookingdates\":{"
                        + "\"checkin\":\"2025-02-10\","
                        + "\"checkout\":\"2025-02-15\""
                        + "}"
                        + "}";

        bookingId = RestAssured.given()
                .contentType("application/json")
                .body(bookingPayload)
                .post("/booking")
                .jsonPath().getInt("bookingid");
    }

    @AfterAll
    public static void cleanup() {
        RestAssured.given()
                .header("Cookie", "token=" + token)
                .delete("/booking/" + bookingId);
    }
}
