package steps;


import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import utils.BaseTest;

import static org.hamcrest.Matchers.*;

public class BookingGetSteps extends BaseTest {

    @When("user fetches all bookings")
    public void user_fetches_all_bookings() {
        response = request.get("/booking");
    }

    @Then("booking list should be returned")
    public void booking_list_should_be_returned() {
        response.then()
                .statusCode(200)
                .body("$", not(empty()));
    }
}
