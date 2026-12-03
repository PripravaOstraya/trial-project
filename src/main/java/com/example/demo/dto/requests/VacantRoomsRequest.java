package com.example.demo.dto.requests;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record VacantRoomsRequest(@NotNull LocalDateTime from,
                                 @NotNull LocalDateTime to) {
    @JsonIgnore
    @AssertTrue
    public boolean isFromBeforeTo() {
        boolean result = true;
        if (from != null && to != null) {
            result = !from.isAfter(to);
        }
        return result;
    }
}
