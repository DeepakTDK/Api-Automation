Feature: Authentication API

  Scenario: Generate authentication token
    When user generates auth token
    Then auth token should be created successfully
