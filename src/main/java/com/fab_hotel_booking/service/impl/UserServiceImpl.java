package com.fab_hotel_booking.service.impl;

import com.fab_hotel_booking.dtos.*;
import com.fab_hotel_booking.entity.User;
import com.fab_hotel_booking.enums.Role;
import com.fab_hotel_booking.exception.BadRequestException;
import com.fab_hotel_booking.exception.InvalidCredentialsException;
import com.fab_hotel_booking.exception.NotFoundException;
import com.fab_hotel_booking.repository.UserRepository;
import com.fab_hotel_booking.security.JwtUtils;
import com.fab_hotel_booking.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;
    private final JwtUtils jwtUtils;


    @Override
    public ApiResponse<UserDTO> register(RegisterRequest registerRequest) {
        log.info("Register User Request | Email: {}", registerRequest.getEmail());
        if (userRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
            throw new BadRequestException("Email already exists");
        }
        log.info("Register User Request | Email: {}", registerRequest.getEmail());
        Role role = Role.CUSTOMER;
        if (registerRequest.getRole() != null && registerRequest.getRole().equalsIgnoreCase("admin")) {
            log.info("Assigning Role | Email: {} | Role: ADMIN", registerRequest.getEmail());
            role = Role.ADMIN;
        }
        User user = User.builder()
                .name(registerRequest.getName())
                .firstName(registerRequest.getFirstName())
                .lastName(registerRequest.getLastName())
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .phoneNumber(registerRequest.getPhoneNumber())
                .role(role)
                .build();
        User userSaved = userRepository.save(user);
        log.info("User Registered Successfully | UserId: {} | Email: {}",
                userSaved.getId(), userSaved.getEmail());
        UserDTO userDTO = modelMapper.map(userSaved, UserDTO.class);
        return ApiResponse.<UserDTO>builder()
                .message("User Successfully created ").statusCode(201)
                .data(userDTO)
                .build();
    }

    @Override
    public ApiResponse<LoginResponse> login(LoginRequest loginRequest) {
        log.info("Login Request | Email: {}", loginRequest.getEmail());
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> {
                    log.warn("Login Failed | Email not found: {}", loginRequest.getEmail());
                    return new BadRequestException("Email not found");
                });
        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            log.warn("Login Failed | Invalid credentials | Email: {}", loginRequest.getEmail());
            throw new InvalidCredentialsException("Invalid email or password");
        }
        String token = jwtUtils.generateToken(user);
        UserDTO userDTO = modelMapper.map(user, UserDTO.class);
        LoginResponse loginResponse = LoginResponse.builder()
                .token(token)
                .user(userDTO)
                .build();
        log.info("Login Successful | UserId: {} | Email: {}", user.getId(), user.getEmail());
        return ApiResponse.<LoginResponse>builder()
                .statusCode(200)
                .message("User login successfully")
                .data(loginResponse)
                .build();
    }

    @Override
    public ApiResponse<List<UserDTO>> getAllUsers() {
        log.info("Fetching all users");
        List<User> users = userRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        log.info("Successfully fetched all users | Count: {}", users.size());
        List<UserDTO> userDTOs = users.stream()
                .map(user -> modelMapper.map(user, UserDTO.class))
                .toList();
        return ApiResponse.<List<UserDTO>>builder()
                .statusCode(200)
                .message("Users fetched successfully")
                .data(userDTOs)
                .build();
    }

    @Override
    public ApiResponse<List<BookingDTO>> getUserBookingHistory(Long userId) {
        log.info("Fetching booking history | UserId: {}", userId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    log.warn("User not found | UserId: {}", userId);
                    return new NotFoundException(
                            "User not found with id: " + userId
                    );
                });
        if (user.getBookings() == null || user.getBookings().isEmpty()) {
            log.info("No bookings found for user | UserId: {}", userId);
            return ApiResponse.<List<BookingDTO>>builder()
                    .statusCode(200)
                    .message("User has no bookings")
                    .data(List.of())
                    .build();
        }

        List<BookingDTO> bookingDTOs = user.getBookings()
                .stream()
                .map(booking -> modelMapper.map(booking, BookingDTO.class))
                .toList();
        log.info("Booking history fetched successfully | UserId: {} | BookingCount: {}", userId, bookingDTOs.size());
        return ApiResponse.<List<BookingDTO>>builder()
                .statusCode(200)
                .message("User booking history fetched successfully")
                .data(bookingDTOs)
                .build();
    }
    @Override
    public ApiResponse<?> deleteUser(Long userId) {
        log.info("Delete user request | UserId: {}", userId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    log.warn("Delete user failed | User not found | UserId: {}", userId);
                    return new NotFoundException(
                            "User not found with id: " + userId
                    );
                });
        userRepository.delete(user);
        log.info("User deleted successfully | UserId: {}", userId);
        return ApiResponse.builder()
                .statusCode(200)
                .message("User deleted successfully")
                .data(null)
                .build();
    }

    @Override
    public ApiResponse<UserDTO> getUserById(Long userId) {
        log.info("Fetching user by id | UserId: {}", userId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    log.warn("User not found| UserId: {}", userId);
                    return new NotFoundException(
                            "User not found with id: " + userId
                    );
                });
        UserDTO userDTO = modelMapper.map(user, UserDTO.class);
        log.info("User fetched successfully | UserId: {}", userId);
        return ApiResponse.<UserDTO>builder()
                .statusCode(200)
                .message("User fetched successfully")
                .data(userDTO)
                .build();
    }

    @Override
    public ApiResponse<UserDTO> getMyInfo(String email) {
        log.info("Fetching current user information | Email: {}", email);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.warn("User not found while fetching current user information | Email: {}", email);
                    return new NotFoundException(
                            "User not found with email: " + email
                    );
                });
        UserDTO userDTO = modelMapper.map(user, UserDTO.class);
        log.info("User information fetched successfully | UserId: {} | Email: {}",
                user.getId(), user.getEmail());
        return ApiResponse.<UserDTO>builder()
                .statusCode(200)
                .message("User information fetched successfully")
                .data(userDTO)
                .build();
    }
}
