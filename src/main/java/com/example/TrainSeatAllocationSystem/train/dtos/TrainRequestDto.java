package com.example.TrainSeatAllocationSystem.train.dtos;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
public class TrainRequestDto {

    @NotNull(message = "Train number is required")
    private int trainNumber;

    @NotNull(message = "Train name is required")
    @Size(min = 3, max = 100,
            message = "Train name must be between 3 and 100 characters")
    private String trainName;

    @NotBlank(message = "Source station is required")
    private String source;
    @NotBlank(message = "Destination station is required")
    private String destination;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    private LocalTime arrivalTime;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    private LocalTime departureTime;

}
