Feature: Get Booking API

  Scenario: Fetch all bookings
    When user fetches all bookings
    Then booking list should be returned
