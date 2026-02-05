package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.BaseTest;

public class BookingCreateSteps extends BaseTest {

    @When("user creates a new booking")
    public void user_creates_a_new_booking() {

        String payload = "{"
                + "\"firstname\":\"Deepak\","
                + "\"lastname\":\"Kumar\","
                + "\"totalprice\":1200,"
                + "\"depositpaid\":true,"
                + "\"bookingdates\":{"
                +     "\"checkin\":\"2025-02-10\","
                +     "\"checkout\":\"2025-02-15\""
                + "},"
                + "\"additionalneeds\":\"Breakfast\""
                + "}";

        response = request
                .body(payload)
                .post("/booking");

        bookingId = response.jsonPath().getInt("bookingid");
    }

    @Then("booking should be created successfully")
    public void booking_should_be_created_successfully() {
        response.then().statusCode(200);
    }
}
