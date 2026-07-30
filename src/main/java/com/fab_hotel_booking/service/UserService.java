package com.fab_hotel_booking.service;

import com.fab_hotel_booking.dtos.*;


import java.util.List;

public interface UserService {

    ApiResponse<UserDTO> register(RegisterRequest registerRequest);

    ApiResponse<LoginResponse> login(LoginRequest loginRequest);

    ApiResponse<List<UserDTO>> getAllUsers();

    ApiResponse<List<BookingDTO>> getUserBookingHistory(Long userId);

    ApiResponse<?> deleteUser(Long userId);

    ApiResponse<UserDTO> getUserById(Long userId);

    ApiResponse<UserDTO> getMyInfo(String email);


}
