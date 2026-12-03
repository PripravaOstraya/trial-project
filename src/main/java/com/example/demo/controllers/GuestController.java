package com.example.demo.controllers;

import com.example.demo.dto.requests.GuestRequest;
import com.example.demo.dto.responses.BookingResponse;
import com.example.demo.dto.responses.ErrorResponse;
import com.example.demo.dto.responses.GuestResponse;
import com.example.demo.dto.responses.RoomResponse;
import com.example.demo.entities.Guest;
import com.example.demo.mappers.GuestMapper;
import com.example.demo.services.GuestService;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Guest")
@RestController
@ApiResponse(responseCode = "500", description = "Internal server error",
        content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
@RequestMapping("/guests")
public class GuestController {
    private GuestService guestService;
    private GuestMapper guestMapper;

    public GuestController(GuestService guestService, GuestMapper guestMapper) {
        this.guestService = guestService;
        this.guestMapper = guestMapper;
    }

    @ApiResponse(responseCode = "200", description = "Ok",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = GuestResponse.class))))
    @GetMapping
    public ResponseEntity<List<GuestResponse>> listGuests() {
        List<Guest> guests = guestService.listGuests();

        return ResponseEntity.status(HttpStatus.OK).body(guestMapper.toResponseList(guests));
    }

    @ApiResponse(responseCode = "201", description = "Created",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = GuestResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid request body",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping
    public ResponseEntity<GuestResponse> createGuest(@Valid @RequestBody GuestRequest request) {
        Guest newGuest = guestMapper.toEntity(request);

        Guest createdGuest = guestService.createGuest(newGuest);

        return ResponseEntity.status(HttpStatus.CREATED).body(guestMapper.toResponse(createdGuest));
    }

    @ApiResponse(responseCode = "200", description = "Ok",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = GuestResponse.class)))
    @ApiResponse(responseCode = "404", description = "Guest not found",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    public ResponseEntity<GuestResponse> getGuestById(@PathVariable String id) {
        Guest guest = guestService.getGuestById(id);

        return ResponseEntity.status(HttpStatus.OK).body(guestMapper.toResponse(guest));
    }

    @ApiResponse(responseCode = "200", description = "Ok",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = GuestResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid request body",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Guest not found",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping("/{id}")
    public ResponseEntity<GuestResponse> updateGuest(@PathVariable String id, @Valid @RequestBody GuestRequest request) {
        Guest updGuest = guestMapper.toEntity(request);

        Guest updatedGuest = guestService.updateGuest(id, updGuest);

        return ResponseEntity.status(HttpStatus.OK).body(guestMapper.toResponse(updatedGuest));
    }
}
