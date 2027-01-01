package com.example.TrainSeatAllocationSystem.seat.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class SeatRequestDto {

    @NotNull(message = "Seat number is required")
    @Min(value = 1, message = "Seat number must be greater than 0")
    private int seatNo;

    @NotBlank(message = "Berth type is required")
    private String berthType;

    @NotNull(message = "Availability status is required")
    private Boolean available;
}
