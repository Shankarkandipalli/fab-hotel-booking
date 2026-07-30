package com.fab_hotel_booking.exception;

public class InvalidBookingException extends RuntimeException{
    public InvalidBookingException(String message){
        super(message);
    }
}
