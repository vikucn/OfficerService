package com.officer.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.officer.dto.BookingHistoryResponse;
import com.officer.dto.BookingStatusUpdateRequest;
import com.officer.model.Booking;

@FeignClient(url ="http://localhost:8082" ,name = "BookingService")
public interface BookingClient {
	
	
	 @PutMapping("/booking/pickup/{bookingId}")
	    Booking updatePickup(
	        @PathVariable("bookingId") int bookingId,
	        @RequestParam("pickupTime") LocalDateTime pickupTime
	    );

	    @PutMapping("/booking/drop/{bookingId}")
	    Booking updateDrop(
	        @PathVariable("bookingId") int bookingId,
	        @RequestParam("dropTime") LocalDateTime dropTime
	    );

	    @PutMapping("/booking/bookings/{bookingId}/status")
	    ResponseEntity<?> updateBookingStatus(
	        @PathVariable("bookingId") int bookingId,
	        @RequestBody BookingStatusUpdateRequest request
	    );

	    @GetMapping("/booking/history/{customerId}")
	    List<BookingHistoryResponse> getBookingHistory(
	        @PathVariable("customerId") int customerId
	    );

	    @GetMapping("/booking/filter")
	    List<Booking> getBookingHistoryWithFilter(
	        @RequestParam("startDate") LocalDateTime startDate,
	        @RequestParam("endDate") LocalDateTime endDate
	    );
	
	
	

}
