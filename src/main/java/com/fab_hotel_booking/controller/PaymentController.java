package com.fab_hotel_booking.controller;

import com.fab_hotel_booking.dtos.ApiResponse;
import com.fab_hotel_booking.dtos.PaymentDTO;
import com.fab_hotel_booking.dtos.PaymentRequestDTO;
import com.fab_hotel_booking.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/payment")
@Tag(
        name = "Payment APIs",
        description = "APIs for creating and verifying hotel payments"
)
public class PaymentController {

    private final PaymentService paymentService;

    @Operation(
            summary = "Create payment",
            description = "Creates a payment for a pending booking"
    )

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<PaymentDTO>> createPayment(@RequestBody PaymentRequestDTO request) {
        ApiResponse<PaymentDTO> response = paymentService.createPayment(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Verify payment",
            description = "Verifies Razorpay payment and confirms the booking"
    )
    @PostMapping("/verify")
    public ResponseEntity<ApiResponse<PaymentDTO>> verifyPayment(
            @RequestParam Long paymentId,
            @RequestParam String razorpayPaymentId,
            @RequestParam String razorpayOrderId,
            @RequestParam String razorpaySignature) {
        return ResponseEntity.ok(
                paymentService.verifyPayment(
                        paymentId,
                        razorpayPaymentId,
                        razorpayOrderId,
                        razorpaySignature
                )
        );
    }
}
