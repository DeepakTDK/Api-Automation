package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.BaseTest;

public class BookingUpdateSteps extends BaseTest {

    @When("user updates the booking")
    public void user_updates_the_booking() {

        String payload =
                "{"
                        + "\"firstname\":\"Updated\","
                        + "\"lastname\":\"User\","
                        + "\"totalprice\":1500,"
                        + "\"depositpaid\":true,"
                        + "\"bookingdates\":{"
                        +     "\"checkin\":\"2025-02-20\","
                        +     "\"checkout\":\"2025-02-25\""
                        + "},"
                        + "\"additionalneeds\":\"Lunch\""
                        + "}";

        response = request
                .header("Cookie", "token=" + token)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body(payload)
                .put("/booking/" + bookingId);
    }

    @Then("booking should be updated successfully")
    public void booking_should_be_updated_successfully() {
        response.then().statusCode(200);
    }
}
