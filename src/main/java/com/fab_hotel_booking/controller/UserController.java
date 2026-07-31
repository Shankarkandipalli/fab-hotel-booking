package com.fab_hotel_booking.controller;

import com.fab_hotel_booking.dtos.*;
import com.fab_hotel_booking.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/hotel")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserDTO>> registerUser(@RequestBody @Valid RegisterRequest registerRequest) {
        ApiResponse<UserDTO> registerUsers = userService.register(registerRequest);
        return new ResponseEntity<>(registerUsers, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> loginUser(@RequestBody LoginRequest loginRequest) {
        ApiResponse<LoginResponse> loginUsers = userService.login(loginRequest);
        return new ResponseEntity<>(loginUsers, HttpStatus.OK);
    }

    @GetMapping("/all")
   // @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<UserDTO>>> getAllUsersData() {
        ApiResponse<List<UserDTO>> response = userService.getAllUsers();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}/bookings")
    public ResponseEntity<ApiResponse<List<BookingDTO>>> getUserBookingHistory(@PathVariable Long userId) {
        ApiResponse<List<BookingDTO>> response = userService.getUserBookingHistory(userId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{userId}")
  //  @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> deleteUser(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.deleteUser(userId));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserDTO>> getUserById(@PathVariable Long userId) {

        ApiResponse<UserDTO> response = userService.getUserById(userId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserDTO>> getMyInfo(
            Authentication authentication) {
        return ResponseEntity.ok(
                userService.getMyInfo(authentication.getName())
        );
    }


}
