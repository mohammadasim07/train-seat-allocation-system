package com.example.TrainSeatAllocationSystem.bay.dtos;


import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BayRequestDto {

    @NotNull(message = "Bay number should not be NULL")
    private int bayNumber;

}
