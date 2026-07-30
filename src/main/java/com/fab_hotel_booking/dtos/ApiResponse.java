package com.fab_hotel_booking.dtos;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;

@Builder
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ApiResponse<T>( int statusCode,String message,
                              T data) {
}
