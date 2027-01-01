package com.example.TrainSeatAllocationSystem.bay.dtos;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BayResponseDto {
    private Long id;
    private int bayNumber;

}
