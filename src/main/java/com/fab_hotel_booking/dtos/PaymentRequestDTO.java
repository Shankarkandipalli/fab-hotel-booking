package com.fab_hotel_booking.dtos;

import com.fab_hotel_booking.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequestDTO {

    private Long bookingId;
    private PaymentMethod paymentMethod;
}
