package com.fab_hotel_booking.controller;

import com.fab_hotel_booking.dtos.ApiResponse;
import com.fab_hotel_booking.dtos.BookingDTO;
import com.fab_hotel_booking.service.BookingService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/booking")
@Tag(
        name = "Booking APIs",
        description = "APIs for creating and managing hotel bookings"
)
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/book-room/{roomId}/{userId}")
 //   @PreAuthorize("hasAuthority('ADMIN') or hasAuthority('USER')")
    public ResponseEntity<ApiResponse<BookingDTO>> saveBooking(
            @PathVariable Long userId,
            @PathVariable Long roomId,
            @RequestBody BookingDTO bookingDTO) {
        return ResponseEntity.ok(bookingService.saveBooking(userId, roomId, bookingDTO)
        );
    }
    @GetMapping("/all")
  //  @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ApiResponse<List<BookingDTO>>> getAllBookings() {
        ApiResponse<List<BookingDTO>> response = bookingService.getAllBookings();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/get-by-confirmation-code/{confirmationCode}")
    public ResponseEntity<ApiResponse<BookingDTO>> getBookingByConfirmationCode(@PathVariable String confirmationCode) {
        ApiResponse<BookingDTO> response = bookingService.findBookingByConfirmationCode(confirmationCode);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/cancel/{bookingId}")
   // @PreAuthorize("hasAuthority('ADMIN') or hasAuthority('USER')")
    public ResponseEntity<ApiResponse<BookingDTO>> cancelBooking(@PathVariable Long bookingId) {
        ApiResponse<BookingDTO> response = bookingService.cancelBooking(bookingId);
        return ResponseEntity.ok(response);
    }

}

