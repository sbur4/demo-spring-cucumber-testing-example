package org.example.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class HelloStep {

    @Autowired
    private TestRestTemplate restTemplate;

    private ResponseEntity<String> response;

    @Given("the hello service is running")
    public void theHelloServiceIsRunning() {
        assertNotNull(restTemplate, "RestTemplate should not be null!");
    }

    @When("I request hello endpoint with name {string}")
    public void iRequestHelloEndpointWithName(String name) {
        response = restTemplate.getForEntity("/api/hello/" + name, String.class);
    }

    @Then("the response should be {string}")
    public void theResponseShouldBe(String expectedMessage) {
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(expectedMessage, response.getBody());
    }
}