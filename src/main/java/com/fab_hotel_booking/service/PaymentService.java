package com.fab_hotel_booking.service;

import com.fab_hotel_booking.dtos.ApiResponse;
import com.fab_hotel_booking.dtos.PaymentDTO;
import com.fab_hotel_booking.dtos.PaymentRequestDTO;

public interface PaymentService {

    ApiResponse<PaymentDTO> createPayment(PaymentRequestDTO request);

    ApiResponse<PaymentDTO> verifyPayment(
            Long paymentId,
            String razorpayPaymentId,
            String razorpayOrderId,
            String razorpaySignature
    );



}
