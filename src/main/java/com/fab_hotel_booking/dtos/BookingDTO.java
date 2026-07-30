package com.fab_hotel_booking.dtos;

import com.fab_hotel_booking.entity.Room;
import com.fab_hotel_booking.entity.User;
import com.fab_hotel_booking.enums.BookingStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;


@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@Data
public class BookingDTO {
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
    private int totalNumOfGuests;
    private int totalNumOfRooms;
    private String bookingConfirmationCode;
    @Enumerated(EnumType.STRING)
    private BookingStatus status;
    private final LocalDateTime createdAt = LocalDateTime.now();
    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, optional = false)
    private User user;
    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, optional = false)
    private Room room;


}
