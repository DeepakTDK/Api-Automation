package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.BaseTest;

public class BookingDeleteSteps extends BaseTest {

    @When("user deletes the booking")
    public void user_deletes_the_booking() {

        response = request
                .header("Cookie", "token=" + token)
                .header("Accept", "application/json")
                .delete("/booking/" + bookingId);
    }

    @Then("booking should be deleted successfully")
    public void booking_should_be_deleted_successfully() {
        response.then().statusCode(201);
    }
}
