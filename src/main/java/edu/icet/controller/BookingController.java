package edu.icet.controller;

import edu.icet.model.dto.BookingRequestDTO;
import edu.icet.model.dto.BookingResponseDTO;
import edu.icet.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/confirm")
    public ResponseEntity<BookingResponseDTO> confirmBooking(@RequestBody BookingRequestDTO bookingRequest) {

        BookingResponseDTO response = bookingService.confirmBooking(bookingRequest);
        return ResponseEntity.ok(response);
    }
}
