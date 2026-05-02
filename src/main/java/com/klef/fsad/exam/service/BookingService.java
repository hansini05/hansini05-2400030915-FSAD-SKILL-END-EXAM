package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.repository.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public Booking addBooking(Booking booking) {
        if (booking.getBookingId() == null) {
            throw new IllegalArgumentException("Booking ID must not be null");
        }
        return bookingRepository.save(booking);
    }

    public String deleteBooking(Long id) {
        if (!bookingRepository.existsById(id)) {
            return "Booking not found";
        }
        bookingRepository.deleteById(id);
        return "Booking deleted successfully";
    }
}