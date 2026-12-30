package com.example.TrainSeatAllocationSystem.seat.dtos;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class SeatResponseDto {
    private Long id;

    private int seatNo;
    private String berthType;
    private boolean available;

}
