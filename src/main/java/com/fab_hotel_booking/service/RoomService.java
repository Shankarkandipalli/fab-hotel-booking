package com.fab_hotel_booking.service;

import com.fab_hotel_booking.dtos.ApiResponse;
import com.fab_hotel_booking.dtos.RoomDTO;
import com.fab_hotel_booking.enums.RoomType;

import java.time.LocalDate;
import java.util.List;

public interface RoomService {

    ApiResponse<RoomDTO> addNewRoom(RoomDTO roomDTO);

    ApiResponse<List<String>> getAllRoomType();

    ApiResponse<List<RoomDTO>> getAllRooms();

    ApiResponse<RoomDTO> getRoomById(Long roomId);

    ApiResponse<RoomDTO> updateRoom(Long roomId, RoomDTO roomDTO);

    ApiResponse<Void> deleteRoom(Long roomId);

    ApiResponse<List<RoomDTO>> getAvailableRoomsByDateAndType(
            LocalDate checkInDate,
            LocalDate checkOutDate,
            RoomType roomType);

    ApiResponse<List<RoomDTO>> getAllAvailableRooms();
}