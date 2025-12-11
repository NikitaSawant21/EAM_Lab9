package com.example.demo.controller;

import com.example.demo.entity.Booking;
import com.example.demo.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    // ➤ addBooking() : ADD a booking (POST)
    @PostMapping("/add")
    public Booking addBooking(@RequestBody Booking booking) {
        return bookingRepository.save(booking);
    }

    // ➤ bookingDetails() : GET booking details by ID (GET)
    @GetMapping("/get/{id}")
    public Booking getBooking(@PathVariable int id) {
        return bookingRepository.findById(id).orElse(null);
    }
}
