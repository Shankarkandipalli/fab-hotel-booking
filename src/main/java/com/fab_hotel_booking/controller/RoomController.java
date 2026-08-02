package com.fab_hotel_booking.controller;

import com.fab_hotel_booking.dtos.ApiResponse;
import com.fab_hotel_booking.dtos.RoomDTO;
import com.fab_hotel_booking.enums.RoomType;
import com.fab_hotel_booking.service.RoomService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/rooms")

@Tag(
        name = "Room APIs",
        description = "APIs for managing hotel rooms"
)
public class RoomController {

    private final RoomService roomService;

    @PostMapping("/add")
   // @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ApiResponse<RoomDTO>> addRoom(@RequestBody RoomDTO roomDTO) {
        ApiResponse<RoomDTO> response = roomService.addNewRoom(roomDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/types")
    public ResponseEntity<ApiResponse<List<String>>> getAllRoomTypes() {
        return ResponseEntity.ok(roomService.getAllRoomType());
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<RoomDTO>>> getAllRooms() {
        return ResponseEntity.ok(roomService.getAllRooms());
    }

    @GetMapping("/room-by-id/{roomId}")
    public ResponseEntity<ApiResponse<RoomDTO>> getRoomById(@PathVariable Long roomId) {
        return ResponseEntity.ok(roomService.getRoomById(roomId));

    }

    @PutMapping("/update/{roomId}")
  //  @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ApiResponse<RoomDTO>> updateRoom(@PathVariable Long roomId, @RequestBody RoomDTO roomDTO) {
        return ResponseEntity.ok(roomService.updateRoom(roomId, roomDTO));

    }
    @DeleteMapping("/delete/{roomId}")
  //  @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ApiResponse<?>> deleteRoom(@PathVariable Long roomId){
     return ResponseEntity.ok(roomService.deleteRoom(roomId));
    }

    @GetMapping("/available-rooms-by-date-and-type")
    public ResponseEntity<ApiResponse<List<RoomDTO>>> getAvailableRoomsByDateAndType(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkInDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOutDate,
            @RequestParam RoomType roomType){
        return ResponseEntity.ok(
                roomService.getAvailableRoomsByDateAndType
                        (checkInDate, checkOutDate, roomType));
    }
    @GetMapping("/all-available-rooms")
    public ResponseEntity<ApiResponse<List<RoomDTO>>> getAllAvailableRooms(){
        return ResponseEntity.ok(roomService.getAllAvailableRooms());
    }





}
