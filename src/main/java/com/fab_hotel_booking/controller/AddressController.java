package com.fab_hotel_booking.controller;

import com.fab_hotel_booking.dtos.AddressDTO;
import com.fab_hotel_booking.dtos.ApiResponse;
import com.fab_hotel_booking.service.AddressService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/address")
@Tag(
        name = "Address APIs",
        description = "APIs for managing user addresses"
)
public class AddressController {

    private final AddressService addressService;

    @PostMapping("/create/{userId}")
    public ResponseEntity<ApiResponse<AddressDTO>> createAddress(@PathVariable Long userId, @RequestBody AddressDTO addressDTO) {
        ApiResponse<AddressDTO> response = addressService.createAddress(userId, addressDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<AddressDTO>> getAddressByUserId(@PathVariable Long userId) {
        ApiResponse<AddressDTO> response = addressService.getAddressByUserId(userId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update/{userId}")
    public ResponseEntity<ApiResponse<AddressDTO>> updateAddress(@PathVariable Long userId, @RequestBody AddressDTO addressDTO) {
        ApiResponse<AddressDTO> response = addressService.updateAddress(userId, addressDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{userId}")
    public ResponseEntity<ApiResponse<?>> deleteAddress(@PathVariable Long userId) {
        ApiResponse<?> response = addressService.deleteAddress(userId);
        return ResponseEntity.ok(response);
    }

}
