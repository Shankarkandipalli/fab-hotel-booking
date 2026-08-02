package com.fab_hotel_booking.dtos;

import lombok.*;

@Setter
@Getter
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentReceiptDTO {

    private PaymentDTO payment;
    private BookingDTO booking;

}