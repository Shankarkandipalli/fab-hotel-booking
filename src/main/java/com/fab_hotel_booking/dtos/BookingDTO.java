package com.fab_hotel_booking.dtos;

import com.fab_hotel_booking.enums.BookingStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;


@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@Data
public class BookingDTO {

    private Long id;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private LocalTime checkInTime;
    private LocalTime checkOutTime;
    private int numOfAdults;
    private int numOfChildren;
    private BigDecimal totalPrice;
    private int totalNumOfGuests;
    private int totalNumOfRooms;
    private String bookingConfirmationCode;
    private BookingStatus status;
    private LocalDateTime createdAt ;
    private UserDTO user;
    private RoomDTO room;


}
