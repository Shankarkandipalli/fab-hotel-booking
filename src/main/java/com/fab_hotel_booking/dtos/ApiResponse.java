package com.fab_hotel_booking.dtos;

public record ApiResponse<T>( int statusCode,String message,

                             T data) {
}
