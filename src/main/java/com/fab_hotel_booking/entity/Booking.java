package com.fab_hotel_booking.entity;

import com.fab_hotel_booking.enums.BookingStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "bookings")
@Entity
@Builder
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull(message = "check in date is required")
    private LocalDate checkInDate;
    @Future(message = "check out date must be in the future")
    private LocalDate checkOutDate;
    private LocalTime checkInTime;
    private LocalTime checkOutTime;
    @NotNull(message = "Number of adults must not be less that 1")
    private int numOfAdults;
    @Min(value = 0, message = "Number of children must not be less that 0")
    private int numOfChildren;
    @Column(nullable = false)
    private BigDecimal totalPrice;
    private LocalDateTime expiresAt;
    private int totalNumOfGuests;
    private int totalNumOfRooms;
    private String bookingConfirmationCode;
    @Enumerated(EnumType.STRING)
    private BookingStatus status;
    private final LocalDateTime createdAt = LocalDateTime.now();
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="user_id",nullable = false)
    private User user;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "room_id",nullable = false)
    private Room room;


}
