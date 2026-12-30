package com.example.TrainSeatAllocationSystem.bay.dtos;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class BayResponseDto {
    private Long id;
    private int bayNumber;
}
