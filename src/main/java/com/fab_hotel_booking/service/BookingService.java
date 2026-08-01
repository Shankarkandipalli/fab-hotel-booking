package com.fab_hotel_booking.service;

import com.fab_hotel_booking.dtos.ApiResponse;
import com.fab_hotel_booking.dtos.BookingDTO;


import java.util.List;

public interface BookingService {

    ApiResponse<BookingDTO>saveBooking(Long userId, Long roomId, BookingDTO bookingDTO);

    ApiResponse<BookingDTO>findBookingByConfirmationCode(String confirmationCode);

    ApiResponse<List<BookingDTO>> getAllBookings();

    ApiResponse<BookingDTO> cancelBooking(Long bookingId);

}
