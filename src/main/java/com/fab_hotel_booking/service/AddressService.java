package com.fab_hotel_booking.service;

import com.fab_hotel_booking.dtos.AddressDTO;
import com.fab_hotel_booking.dtos.ApiResponse;
public interface AddressService {
    ApiResponse<AddressDTO> createAddress(Long userId,AddressDTO addressDTO);
    ApiResponse<AddressDTO> getAddressByUserId(Long userId);
    ApiResponse<AddressDTO> updateAddress(Long userId, AddressDTO addressDTO);
    ApiResponse<?> deleteAddress(Long userId);
}
