package com.officer.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.officer.dto.BookingHistoryResponse;
import com.officer.dto.BookingStatusUpdateRequest;
import com.officer.model.Booking;
import com.officer.service.BookingClient;



@RestController
@RequestMapping("/officer")
public class OfficerController {
	
	@Autowired
	private BookingClient bookingClient;

    @PutMapping("/pickup/{bookingId}")
    public ResponseEntity<Booking> updatePickup(
            @PathVariable int bookingId,
            @RequestParam String pickupTime // in ISO format: "2025-08-23T10:15:30"
    ) {
    	 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yy/MM/dd, hh:mm a");
        LocalDateTime pickupDateTime = LocalDateTime.parse(pickupTime.trim(),formatter);
        Booking booking = bookingClient.updatePickup(bookingId, pickupDateTime);
        return ResponseEntity.ok(booking);
    }
    
    @PutMapping("/drop/{bookingId}")
    public ResponseEntity<Booking> updateDrop(
            @PathVariable int bookingId,
            @RequestParam String dropTime // in ISO format
    ) {
    	 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yy/MM/dd, hh:mm a");
        LocalDateTime dropDateTime = LocalDateTime.parse(dropTime.trim(), formatter);
        Booking booking = bookingClient.updateDrop(bookingId, dropDateTime);
        return ResponseEntity.ok(booking);
    }
    
    @PutMapping("/bookings/{bookingId}/status")
    public ResponseEntity<?> updateBookingStatus(
            @PathVariable int bookingId,
            @RequestBody BookingStatusUpdateRequest request) {

        return bookingClient.updateBookingStatus(bookingId, request);
    }
    
    @GetMapping("/history/{customerId}")
    public ResponseEntity<List<BookingHistoryResponse>> getBookingHistory(
            @PathVariable int customerId) {
        List<BookingHistoryResponse> history = bookingClient.getBookingHistory(customerId);
        if (history.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(history);
    }
    
	
    @GetMapping("/filter")
    public ResponseEntity<List<Booking>> getAllBookingsWithFilter(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam("endDate")   @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate
    ) {
        return ResponseEntity.ok(bookingClient.getBookingHistoryWithFilter(startDate, endDate));
    }
	
    
    
    
}
