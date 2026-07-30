package com.fab_hotel_booking.entity;

import com.fab_hotel_booking.enums.RoomType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "rooms")
@Entity
@Builder
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private RoomType type;
    @NotNull(message = "Room price is required")
    private BigDecimal roomPrice;
    @NotBlank(message = "Room description is required")
    private String roomDescription;
    @NotBlank(message = "Room number is required")
    private String roomNumber;
    private String roomPhotoUrl;
    private final LocalDateTime createdDate = LocalDateTime.now();
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true,mappedBy = "booking")
    private List<Booking> bookings = new ArrayList<>();




}
