package com.fab_hotel_booking.service.impl;

import com.fab_hotel_booking.dtos.ApiResponse;
import com.fab_hotel_booking.dtos.RoomDTO;
import com.fab_hotel_booking.entity.Room;
import com.fab_hotel_booking.enums.RoomType;
import com.fab_hotel_booking.exception.BadRequestException;
import com.fab_hotel_booking.exception.NotFoundException;
import com.fab_hotel_booking.repository.RoomRepository;
import com.fab_hotel_booking.service.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;


@RequiredArgsConstructor
@Slf4j
@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final ModelMapper modelMapper;

    @Override
    public ApiResponse<RoomDTO> addNewRoom(RoomDTO request) {
        log.info("Adding new room | RoomNumber: {}", request.getRoomNumber());
        if (roomRepository.existsByRoomNumber(request.getRoomNumber())) {
            log.warn("Room creation failed | Room number already exists: {}",
                    request.getRoomNumber());
            throw new BadRequestException(
                    "Room number already exists: " + request.getRoomNumber()
            );
        }
        Room room = modelMapper.map(request, Room.class);
        Room savedRoom = roomRepository.save(room);
        log.info("Room added successfully | RoomId: {} | RoomNumber: {}", savedRoom.getId(), savedRoom.getRoomNumber());
        RoomDTO roomDTO = modelMapper.map(savedRoom, RoomDTO.class);
        return ApiResponse.<RoomDTO>builder()
                .statusCode(201)
                .message("Room added successfully")
                .data(roomDTO)
                .build();
    }

    @Override
    public ApiResponse<List<String>> getAllRoomType() {
        List<String> roomTypes = roomRepository.findDistinctRoomTypes();
        return ApiResponse.<List<String>>builder()
                .statusCode(200)
                .message("Room types fetched successfully")
                .data(roomTypes)
                .build();
    }

    @Override
    public ApiResponse<List<RoomDTO>> getAllRooms() {
        log.info("Fetching all rooms");
        List<Room> rooms = roomRepository.findAll(
                Sort.by(Sort.Direction.ASC, "id")
        );
        log.info("Rooms fetched successfully | Count: {}", rooms.size());
        List<RoomDTO> roomDTOs = rooms.stream()
                .map(room -> modelMapper.map(room, RoomDTO.class))
                .toList();
        return ApiResponse.<List<RoomDTO>>builder()
                .statusCode(200)
                .message("Rooms fetched successfully")
                .data(roomDTOs)
                .build();
    }

    @Override
    public ApiResponse<RoomDTO> getRoomById(Long roomId) {
        log.info("Fetching room by id | RoomId: {}", roomId);
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> {
                    log.warn("Room not found | RoomId: {}", roomId);
                    return new NotFoundException(
                            "Room not found with id: " + roomId
                    );
                });
        RoomDTO roomDTO = modelMapper.map(room, RoomDTO.class);
        log.info("Room fetched successfully | RoomId: {}", roomId);
        return ApiResponse.<RoomDTO>builder()
                .statusCode(200)
                .message("Room fetched successfully")
                .data(roomDTO)
                .build();
    }

    @Override
    public ApiResponse<RoomDTO> updateRoom(Long roomId, RoomDTO roomDTO) {
        log.info("Fetching rooms by id | RoomId: {}", roomId);
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> {
                    log.warn("Room not found |  RoomId: {}", roomId);
                    return new NotFoundException(
                            "Room not found with id: " + roomId
                    );
                });
        if (roomDTO.getRoomType()!=null) room.setRoomType(roomDTO.getRoomType());
        if (roomDTO.getRoomNumber()!=null) room.setRoomNumber(roomDTO.getRoomNumber());
        if (roomDTO.getRoomPrice()!=null) room.setRoomPrice(roomDTO.getRoomPrice());
        if (roomDTO.getRoomDescription()!=null) room.setRoomDescription(roomDTO.getRoomDescription());
        if (roomDTO.getRoomPhotoUrl()!=null) room.setRoomPhotoUrl(roomDTO.getRoomPhotoUrl());
        Room updatedRoom = roomRepository.save(room);
        log.info("Room updated successfully | RoomId: {}", roomId);
        RoomDTO updatedRoomDTO = modelMapper.map(updatedRoom, RoomDTO.class);
        return ApiResponse.<RoomDTO>builder()
                .statusCode(200)
                .message("Room updated successfully")
                .data(updatedRoomDTO)
                .build();
    }

    @Override
    public ApiResponse<Void> deleteRoom(Long roomId) {
        log.info("Delete room request | RoomId: {}", roomId);
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> {
                    log.warn("Room not found| RoomId: {}", roomId);
                    return new NotFoundException(
                            "Room not found with id: " + roomId
                    );
                });
        roomRepository.delete(room);
        log.info("Room deleted successfully | RoomId: {}", roomId);
        return ApiResponse.<Void>builder()
                .statusCode(200)
                .message("Room deleted successfully")
                .data(null)
                .build();
    }

    @Override
    public ApiResponse<List<RoomDTO>> getAvailableRoomsByDateAndType(LocalDate checkInDate, LocalDate checkOutDate, RoomType roomType) {
        log.info("Fetching available rooms | CheckIn: {} | CheckOut: {} | RoomType: {}",
                checkInDate,
                checkOutDate,
                roomType);
        List<Room> availableRooms = roomRepository
                .findAvailableRoomsByDatesAndTypes(checkInDate, checkOutDate, roomType);
        log.info("Available rooms fetched successfully | Count: {}", availableRooms.size());
        List<RoomDTO> roomDTOs = availableRooms.stream()
                .map(room -> modelMapper.map(room, RoomDTO.class))
                .toList();
        return ApiResponse.<List<RoomDTO>>builder()
                .statusCode(200)
                .message("Available rooms fetched successfully")
                .data(roomDTOs)
                .build();
    }

    @Override
    public ApiResponse<List<RoomDTO>> getAllAvailableRooms() {
        log.info("Fetching all available rooms");
        List<Room> availableRooms = roomRepository.getAllAvailableRooms();
        log.info("Available rooms fetch successfully | Count: {}", availableRooms.size());
        List<RoomDTO> roomDTOs = availableRooms.stream()
                .map(room -> modelMapper.map(room, RoomDTO.class))
                .toList();
        return ApiResponse.<List<RoomDTO>>builder()
                .statusCode(200)
                .message("Available rooms fetched successfully")
                .data(roomDTOs)
                .build();
    }
}
