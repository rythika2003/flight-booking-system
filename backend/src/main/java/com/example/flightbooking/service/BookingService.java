// package com.example.flightbooking.service;

// import com.example.flightbooking.entity.Booking;
// import com.example.flightbooking.entity.Flight;
// import com.example.flightbooking.exception.ResourceNotFoundException;
// import com.example.flightbooking.repository.BookingRepository;
// import com.example.flightbooking.repository.FlightRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.util.List;

// @Service
// public class BookingService {

//     @Autowired
//     private BookingRepository bookingRepository;

//     @Autowired
//     private FlightRepository flightRepository;

//     public Booking bookTicket(Long userId, Long flightId, int seats) {

//         Flight flight = flightRepository.findById(flightId)
//                 .orElseThrow(() ->
//                         new ResourceNotFoundException("Flight not found with id: " + flightId)
//                 );

//         if (flight.getAvailableSeats() < seats) {
//             throw new RuntimeException("Not enough seats available");
//         }

//         flight.setAvailableSeats(flight.getAvailableSeats() - seats);
//         flightRepository.save(flight);

//         Booking booking = new Booking();
//         booking.setUserId(userId);
//         booking.setFlightId(flightId);
//         booking.setSeatsBooked(seats);
//         booking.setStatus("BOOKED");

//         return bookingRepository.save(booking);
//     }

//     public List<Booking> getUserBookings(Long userId) {
//         return bookingRepository.findByUserId(userId);
//     }
// }
package com.example.flightbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.flightbooking.dto.BookingRequest;
import com.example.flightbooking.entity.Booking;
import com.example.flightbooking.entity.Flight;
import com.example.flightbooking.repository.BookingRepository;
import com.example.flightbooking.repository.FlightRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FlightRepository flightRepository;

    // =========================
    // CREATE BOOKING
    // =========================
    @Transactional
    public Booking createBooking(BookingRequest request) {

        // ✅ VALIDATION
        if (request.getFlightId() == null) {
            throw new RuntimeException("Flight ID cannot be null");
        }

        if (request.getUserId() == null) {
            throw new RuntimeException("User ID cannot be null");
        }

        if (request.getSeats() <= 0) {
            throw new RuntimeException("Seats must be at least 1");
        }

        // ✅ FIND FLIGHT
        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        // ✅ CHECK SEATS
        if (flight.getAvailableSeats() < request.getSeats()) {
            throw new RuntimeException("Not enough seats available");
        }

        // ✅ UPDATE SEATS
        flight.setAvailableSeats(
                flight.getAvailableSeats() - request.getSeats()
        );
        flightRepository.save(flight);

        // ✅ CREATE BOOKING
        Booking booking = new Booking();
        booking.setUserId(request.getUserId());
        booking.setFlightId(request.getFlightId());
        booking.setSeatsBooked(request.getSeats());
        booking.setStatus("BOOKED");

        return bookingRepository.save(booking);
    }

    // =========================
    // GET ALL BOOKINGS
    // =========================
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // =========================
    // GET BOOKING BY ID
    // =========================
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    // =========================
    // GET BOOKINGS BY USER ID
    // =========================
    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    // =========================
    // CANCEL BOOKING
    // =========================
    @Transactional
    public String cancelBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if ("CANCELLED".equalsIgnoreCase(booking.getStatus())) {
            throw new RuntimeException("Booking already cancelled");
        }

        Flight flight = flightRepository.findById(booking.getFlightId())
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        // restore seats
        flight.setAvailableSeats(
                flight.getAvailableSeats() + booking.getSeatsBooked()
        );
        flightRepository.save(flight);

        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);

        return "Booking cancelled successfully";
    }
}