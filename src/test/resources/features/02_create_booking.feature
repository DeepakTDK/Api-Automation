Feature: Create Booking API

  Scenario: Create a booking
    When user creates a new booking
    Then booking should be created successfully
