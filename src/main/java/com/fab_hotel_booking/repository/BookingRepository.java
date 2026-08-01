package com.fab_hotel_booking.repository;

import com.fab_hotel_booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    Optional<Booking> findByBookingConfirmationCode(String confirmationCode);
    @Query("""
        SELECT CASE
            WHEN COUNT(b) = 0 THEN true
            ELSE false
        END
        FROM Booking b
        WHERE b.room.id = :roomId
        AND (
            b.status = 'CONFIRMED'
            OR (
                b.status = 'PENDING'
                AND b.expiresAt > :now
            )
        )
        AND b.checkInDate < :checkOutDate
        AND b.checkOutDate > :checkInDate
    """)
    boolean isRoomAvailable(
            @Param("roomId") Long roomId,
            @Param("checkInDate") LocalDate checkInDate,
            @Param("checkOutDate") LocalDate checkOutDate,
            @Param("now") LocalDateTime now
    );
}
