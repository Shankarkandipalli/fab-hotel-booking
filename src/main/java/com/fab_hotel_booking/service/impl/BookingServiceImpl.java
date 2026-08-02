package com.fab_hotel_booking.service.impl;

import com.fab_hotel_booking.dtos.ApiResponse;
import com.fab_hotel_booking.dtos.BookingDTO;
import com.fab_hotel_booking.entity.Booking;
import com.fab_hotel_booking.entity.Room;
import com.fab_hotel_booking.entity.User;
import com.fab_hotel_booking.enums.BookingStatus;
import com.fab_hotel_booking.exception.NotFoundException;
import com.fab_hotel_booking.repository.BookingRepository;
import com.fab_hotel_booking.repository.RoomRepository;
import com.fab_hotel_booking.repository.UserRepository;
import com.fab_hotel_booking.service.BookingService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Transactional
@Slf4j
@Service
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final ModelMapper modelMapper;

    @Override
    public ApiResponse<BookingDTO> saveBooking(Long userId, Long roomId, BookingDTO request) {
        if (request == null || request.getCheckInDate() == null || request.getCheckOutDate() == null) {
            throw new IllegalArgumentException("Check-in and check-out dates are required");
        }
        if (!request.getCheckInDate().isBefore(request.getCheckOutDate())) {
            throw new IllegalArgumentException("Check-in date must be before check-out date");
        }
        if (request.getCheckInDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Check-in date cannot be in the past");
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + userId));
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new NotFoundException("Room not found with id: " + roomId));
        boolean available = bookingRepository.isRoomAvailable(
                roomId,
                request.getCheckInDate(),
                request.getCheckOutDate(),
                LocalDateTime.now()
        );
        if (!available) {
            throw new IllegalStateException("Room is not available for selected dates");
        }
        long nights = ChronoUnit.DAYS.between(
                request.getCheckInDate(),
                request.getCheckOutDate()
        );
        BigDecimal totalPrice = room.getRoomPrice()
                .multiply(BigDecimal.valueOf(nights));
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setRoom(room);
        booking.setCheckInDate(request.getCheckInDate());
        booking.setCheckOutDate(request.getCheckOutDate());
        booking.setCheckInTime(request.getCheckInTime());
        booking.setCheckOutTime(request.getCheckOutTime());
        booking.setNumOfAdults(request.getNumOfAdults());
        booking.setNumOfChildren(request.getNumOfChildren());
        booking.setTotalNumOfGuests(request.getTotalNumOfGuests());
        booking.setTotalNumOfRooms(request.getTotalNumOfRooms());
        booking.setTotalPrice(totalPrice);
        booking.setStatus(BookingStatus.PENDING);
        booking.setBookingConfirmationCode(generateConfirmationCode());
        booking.setExpiresAt(LocalDateTime.now().plusMinutes(10));
        Booking savedBooking = bookingRepository.save(booking);
        BookingDTO response = modelMapper.map(savedBooking, BookingDTO.class);
        log.info("Booking created successfully. bookingId={}, userId={}, roomId={}", savedBooking.getId(), userId, roomId);
        return ApiResponse.<BookingDTO>builder().statusCode(201)
                .data(response)
                .message("Booking created successfully. Please complete payment within 10 minutes.")
                .build();
    }

    @Override
    public ApiResponse<BookingDTO> findBookingByConfirmationCode(String confirmationCode) {
        log.info("Searching booking with confirmationCode={}", confirmationCode);
        Booking booking = bookingRepository.findByBookingConfirmationCode(confirmationCode)
                .orElseThrow(() -> {
                    log.warn("Booking not found with confirmationCode={}", confirmationCode);
                    return new NotFoundException("Booking not found with confirmation code: " + confirmationCode);
                });
        BookingDTO response = modelMapper.map(booking, BookingDTO.class);
        log.info("Booking found successfully. bookingId={}, confirmationCode={}", booking.getId(), confirmationCode);
        return ApiResponse.<BookingDTO>builder()
                .statusCode(200)
                .data(response)
                .message("Booking found successfully.")
                .build();
    }

    @Override
    public ApiResponse<List<BookingDTO>> getAllBookings() {
        List<Booking> bookings = bookingRepository.findAll();
        if (bookings.isEmpty()) {
            log.info("No bookings found.");
        } else {
            log.info("Fetched {} bookings. exampleBookingIds={}", bookings.size(), bookings.stream().map(Booking::getId).limit(5).toList());
        }
        List<BookingDTO> response = bookings.stream()
                .map(booking -> modelMapper.map(booking, BookingDTO.class))
                .toList();
        return ApiResponse.<List<BookingDTO>>builder()
                .statusCode(200)
                .data(response)
                .message("Bookings retrieved successfully.")
                .build();
    }

    @Override
    public ApiResponse<BookingDTO> cancelBooking(Long bookingId) {
        log.info("Cancelling booking. bookingId={}", bookingId);
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> {
                    log.warn("Booking not found. bookingId={}", bookingId);
                    return new NotFoundException("Booking not found with id: " + bookingId);
                });
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new IllegalStateException("Booking is already cancelled");
        }
        if (booking.getStatus() == BookingStatus.COMPLETED) {
            throw new IllegalStateException("Completed booking cannot be cancelled");
        }
        booking.setStatus(BookingStatus.CANCELLED);
        Booking cancelledBooking = bookingRepository.save(booking);
        BookingDTO response = modelMapper.map(cancelledBooking, BookingDTO.class);
        log.info("Booking cancelled successfully. bookingId={}", bookingId);
        return ApiResponse.<BookingDTO>builder()
                .statusCode(200)
                .data(response)
                .message("Booking cancelled successfully.")
                .build();
    }

    private String generateConfirmationCode() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();
    }
}

