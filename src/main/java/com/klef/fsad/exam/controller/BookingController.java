package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.service.BookingService;

import java.util.Map;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/add")
    public Booking addBooking(@RequestBody Map<String, String> data) {

        Booking booking = new Booking();

        booking.setBookingId(Long.parseLong(data.get("id")));
        booking.setName(data.get("name"));
        booking.setStatus(data.get("status"));

        // date handled automatically by Jackson if passed correctly
        // manual conversion:
        booking.setDate(java.time.LocalDate.parse(
                data.get("date"),
                java.time.format.DateTimeFormatter.ofPattern("dd-MM-yy")
        ));

        return bookingService.addBooking(booking);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteBooking(@PathVariable Long id) {
        return bookingService.deleteBooking(id);
    }
}
