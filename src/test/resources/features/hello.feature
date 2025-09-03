Feature: Hello API

  Scenario: Greet a user by name
    Given the hello service is running
    When I request hello endpoint with name "EPAM"
    Then the response should be "Hello EPAM!"