package com.fab_hotel_booking.service.impl;

import com.fab_hotel_booking.dtos.AddressDTO;
import com.fab_hotel_booking.dtos.ApiResponse;
import com.fab_hotel_booking.entity.Address;
import com.fab_hotel_booking.exception.BadRequestException;
import com.fab_hotel_booking.exception.NotFoundException;
import com.fab_hotel_booking.repository.AddressRepository;
import com.fab_hotel_booking.repository.UserRepository;
import com.fab_hotel_booking.service.AddressService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j
@Service
public class AddressServiceImpl implements AddressService {


    private final AddressRepository addressRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public ApiResponse<AddressDTO> createAddress(Long userId, AddressDTO addressDTO) {
        log.info("Create address request | addressDTO: {}", addressDTO);
        if (addressRepository.existsByUserId(userId)) {
            log.warn("Create address failed | Address already exists for userId: {}", userId);
            throw new BadRequestException("Address already exists for user id: " + userId);
        }

        Address address = modelMapper.map(addressDTO, Address.class);
        address.setUser(userRepository.findById(userId)
                .orElseThrow(() -> {
                    log.warn("Create address failed | User not found | userId: {}", userId);
                    return new NotFoundException("User not found for id: " + userId);
                }));
        Address saved = addressRepository.save(address);
        AddressDTO response = modelMapper.map(saved, AddressDTO.class);
        log.info("Address created successfully | userId: {} | addressId: {}", userId, saved.getId());
        return ApiResponse.<AddressDTO>builder()
                .statusCode(201)
                .message("Address created successfully")
                .data(response)
                .build();
    }
    @Override
    public ApiResponse<AddressDTO> getAddressByUserId(Long userId) {
            log.info("Fetching address | userId: {}", userId);
            Address address = addressRepository.findByUserId(userId)
                    .orElseThrow(() -> {
                        log.warn("Address not found | userId: {}", userId);
                        return new NotFoundException("Address not found for user id: " + userId);
                    });
            AddressDTO response = modelMapper.map(address, AddressDTO.class);
            log.info("Address fetched successfully | userId: {} | addressId: {}", userId, address.getId());
            return ApiResponse.<AddressDTO>builder()
                    .statusCode(200)
                    .message("Address fetched successfully")
                    .data(response)
                    .build();
        }
        @Override
        public ApiResponse<AddressDTO> updateAddress(Long userId, AddressDTO addressDTO) {
            log.info("Update address request | userId: {} | addressDTO: {}", userId, addressDTO);
            Address address = addressRepository.findByUserId(userId)
                    .orElseThrow(() -> {
                        log.warn("Update address failed | Address not found | userId: {}", userId);
                        return new NotFoundException("Address not found for user id: " + userId);
                    });
            if (addressDTO.getAddressLine() != null) address.setAddressLine(addressDTO.getAddressLine());
            if (addressDTO.getCity() != null) address.setCity(addressDTO.getCity());
            if (addressDTO.getState() != null) address.setState(addressDTO.getState());
            if (addressDTO.getCountry() != null) address.setCountry(addressDTO.getCountry());
            if (addressDTO.getPostalCode() != null) address.setPostalCode(addressDTO.getPostalCode());
            Address updated = addressRepository.save(address);
            AddressDTO response = modelMapper.map(updated, AddressDTO.class);
            log.info("Address updated successfully | userId: {} | addressId: {}", userId, updated.getId());
            return ApiResponse.<AddressDTO>builder()
                    .statusCode(200)
                    .message("Address updated successfully")
                    .data(response)
                    .build();
        }

        @Override
        public ApiResponse<?> deleteAddress(Long userId) {
            log.info("Delete address request | userId: {}", userId);
            Address address = addressRepository.findByUserId(userId)
                    .orElseThrow(() -> {
                        log.warn("Delete address failed | Address not found | userId: {}", userId);
                        return new NotFoundException("Address not found for user id: " + userId);
                    });
            addressRepository.delete(address);
            log.info("Address deleted successfully | userId: {} | addressId: {}", userId, address.getId());
            return ApiResponse.builder()
                    .statusCode(200)
                    .message("Address deleted successfully")
                    .data(null)
                    .build();
        }
}
