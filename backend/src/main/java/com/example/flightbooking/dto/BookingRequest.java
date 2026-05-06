// package com.example.flightbooking.dto;

// public class BookingRequest {

//     private Long userId;
//     private Long flightId;
//     private int seats;

//     // GETTERS
//     public Long getUserId() {
//         return userId;
//     }

//     public Long getFlightId() {
//         return flightId;
//     }

//     public int getSeats() {
//         return seats;
//     }

//     // SETTERS
//     public void setUserId(Long userId) {
//         this.userId = userId;
//     }

//     public void setFlightId(Long flightId) {
//         this.flightId = flightId;
//     }

//     public void setSeats(int seats) {
//         this.seats = seats;
//     }
// }
package com.example.flightbooking.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class BookingRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Flight ID is required")
    private Long flightId;

    @Min(value = 1, message = "At least 1 seat must be booked")
    private int seats;

    public BookingRequest() {}

    public Long getUserId() {
        return userId;
    }

    public Long getFlightId() {
        return flightId;
    }

    public int getSeats() {
        return seats;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }
}