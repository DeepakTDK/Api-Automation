Feature: Delete Booking API

  Scenario: Delete a booking
    When user deletes the booking
    Then booking should be deleted successfully
