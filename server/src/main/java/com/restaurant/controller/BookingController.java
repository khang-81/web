package com.restaurant.controller;

import com.restaurant.dto.BookingRequest;
import com.restaurant.entity.Booking;
import com.restaurant.entity.User;
import com.restaurant.repository.BookingRepository;
import com.restaurant.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody BookingRequest request,
                                                @RequestHeader(value = "Authorization", required = false) String authHeader) {
        // In production, extract user from JWT token
        Long userId = 1L; // Default user
        Optional<User> userOpt = userRepository.findById(userId);
        
        if (userOpt.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        Booking booking = new Booking();
        booking.setUser(userOpt.get());
        booking.setName(request.getName());
        booking.setPhone(request.getPhone());
        booking.setAddress(request.getAddress());
        booking.setGuests(request.getGuests());
        booking.setEventDate(request.getEventDate());
        booking.setEventType(request.getEventType());
        booking.setFullService(request.getFullService() != null ? request.getFullService() : false);
        booking.setStatus("Pending");
        
        return ResponseEntity.ok(bookingRepository.save(booking));
    }
    
    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        Long userId = 1L;
        return ResponseEntity.ok(bookingRepository.findByUserId(userId));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        Optional<Booking> booking = bookingRepository.findById(id);
        return booking.map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
}

