package steps;


import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import utils.BaseTest;

import static org.hamcrest.Matchers.*;

public class AuthSteps extends BaseTest {

    @When("user generates auth token")
    public void user_generates_auth_token() {

        String payload = "{ \"username\" : \"admin\", \"password\" : \"password123\" }";

        response = request
                .body(payload)
                .post("/auth");

        token = response.jsonPath().getString("token");
    }

    @Then("auth token should be created successfully")
    public void auth_token_should_be_created_successfully() {
        response.then().statusCode(200);
        assert token != null;
    }
}
