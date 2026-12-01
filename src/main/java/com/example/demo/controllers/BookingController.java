package com.example.demo.controllers;

import com.example.demo.dto.requests.BookingRequest;
import com.example.demo.dto.requests.VacantRoomsRequest;
import com.example.demo.dto.responses.BookingResponse;
import com.example.demo.dto.responses.ErrorResponse;
import com.example.demo.dto.responses.RoomResponse;
import com.example.demo.entities.Room;
import com.example.demo.mappers.RoomMapper;
import com.example.demo.services.BookingService;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Booking")
@RestController
@ApiResponse(responseCode = "500", description = "Internal server error",
        content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
public class BookingController {
    private BookingService bookingService;
    private RoomMapper roomMapper;

    public BookingController(BookingService bookingService, RoomMapper roomMapper) {
        this.bookingService = bookingService;
        this.roomMapper = roomMapper;
    }

    @ApiResponse(responseCode = "200", description = "Ok",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = RoomResponse.class))))
    @ApiResponse(responseCode = "400", description = "Invalid request body",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/rooms/vacant")
    public ResponseEntity<List<RoomResponse>> findVacantRooms(@Valid @ParameterObject VacantRoomsRequest request) {
        List<Room> rooms = bookingService.findVacantRooms(request.from(), request.to());

        return ResponseEntity.status(HttpStatus.OK).body(roomMapper.toResponseList(rooms));
    }

    @ApiResponse(responseCode = "201", description = "Created",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = BookingResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid request body",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Room not found",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "409", description = "Room occupied",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping("/booking")
    public ResponseEntity<BookingResponse> createBooking(@Valid @RequestBody BookingRequest request) {
        BookingResponse response = bookingService.createBooking(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
