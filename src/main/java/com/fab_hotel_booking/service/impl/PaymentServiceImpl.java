package com.fab_hotel_booking.service.impl;


import com.fab_hotel_booking.dtos.ApiResponse;
import com.fab_hotel_booking.dtos.BookingDTO;
import com.fab_hotel_booking.dtos.PaymentDTO;
import com.fab_hotel_booking.dtos.PaymentRequestDTO;
import com.fab_hotel_booking.entity.Booking;
import com.fab_hotel_booking.entity.Payment;
import com.fab_hotel_booking.enums.BookingStatus;
import com.fab_hotel_booking.enums.PaymentMethod;
import com.fab_hotel_booking.enums.PaymentStatus;
import com.fab_hotel_booking.exception.NotFoundException;
import com.fab_hotel_booking.repository.BookingRepository;
import com.fab_hotel_booking.repository.PaymentRepository;
import com.fab_hotel_booking.service.PaymentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j
@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final ModelMapper modelMapper;

    @Override
    public ApiResponse<PaymentDTO> createPayment(PaymentRequestDTO request) {
        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() -> new NotFoundException("Booking not found with id: " + request.getBookingId()));
        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new NotFoundException("Payment cannot be created for booking with status: " + booking.getStatus());
        }
        if (paymentRepository.existsByBookingId(booking.getId())) {
            throw new NotFoundException("Payment already exists for booking: " + booking.getId());
        }

        Payment payment = Payment.builder()
                .booking(booking)
                .paymentMethod(request.getPaymentMethod())
                .amount(booking.getTotalPrice())
                .status(PaymentStatus.PENDING)
                .build();

        if (request.getPaymentMethod() == PaymentMethod.PAY_AT_HOTEL) {
            payment.setStatus(PaymentStatus.PENDING);
            Payment savedPayment = paymentRepository.save(payment);

            PaymentDTO response = modelMapper.map(savedPayment, PaymentDTO.class);
            response.setBookingId(booking.getId());
            response.setBooking(modelMapper.map(booking, BookingDTO.class));

            log.info("Pay at hotel selected. bookingId={}, paymentId={}", booking.getId(), savedPayment.getId());

            return ApiResponse.<PaymentDTO>builder().statusCode(200)
                    .data(response)
                    .message("Booking confirmed. Payment can be made at hotel.")
                    .build();
        }

        if (request.getPaymentMethod() == PaymentMethod.UPI || request.getPaymentMethod() == PaymentMethod.ONLINE) {
            Payment savedPayment = paymentRepository.save(payment);

            PaymentDTO response = modelMapper.map(savedPayment, PaymentDTO.class);
            response.setBookingId(booking.getId());
            response.setBooking(modelMapper.map(booking, BookingDTO.class));

            log.info("Online payment created. bookingId={}, paymentId={}", booking.getId(), savedPayment.getId());

            return ApiResponse.<PaymentDTO>builder().statusCode(200)
                    .data(response)
                    .message("Online payment initiated successfully.")
                    .build();
        }

        throw new NotFoundException("Invalid payment method");
    }

    @Override
    public ApiResponse<PaymentDTO> verifyPayment(
            Long paymentId,
            String razorpayPaymentId,
            String razorpayOrderId,
            String razorpaySignature) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new NotFoundException("Payment not found with id: " + paymentId));

        payment.setRazorpayPaymentId(razorpayPaymentId);
        payment.setRazorpayOrderId(razorpayOrderId);
        payment.setRazorpaySignature(razorpaySignature);
        payment.setStatus(PaymentStatus.SUCCESS);

        Booking booking = payment.getBooking();
        booking.setStatus(BookingStatus.CONFIRMED);

        paymentRepository.save(payment);
        bookingRepository.save(booking);

        PaymentDTO response = modelMapper.map(payment, PaymentDTO.class);
        response.setBookingId(booking.getId());
        response.setBooking(modelMapper.map(booking, BookingDTO.class));

        log.info("Payment successful. paymentId={}, bookingId={}",
                payment.getId(), booking.getId());

        return ApiResponse.<PaymentDTO>builder()
                .statusCode(200)
                .message("Payment successful. Booking confirmed.")
                .data(response)
                .build();
    }

}

