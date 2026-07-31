package com.fab_hotel_booking.dtos;

import com.fab_hotel_booking.entity.Booking;
import com.fab_hotel_booking.enums.RoomType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class RoomDTO {

    private Long id;
    private RoomType roomType;
    private BigDecimal roomPrice;
    private String roomDescription;
    private String roomNumber;
    private String roomPhotoUrl;
    private LocalDateTime createdDate;
    private List<Booking> bookings;


}
