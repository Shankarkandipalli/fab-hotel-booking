package com.fab_hotel_booking.dtos;

import com.fab_hotel_booking.enums.PaymentMethod;
import com.fab_hotel_booking.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentDTO {

    private Long id;
    private Long bookingId;
    private PaymentMethod paymentMethod;
    private PaymentStatus status;
    private BigDecimal amount;
    private String razorpayOrderId;
    private String razorpayPaymentId;
    private BookingDTO booking;
}