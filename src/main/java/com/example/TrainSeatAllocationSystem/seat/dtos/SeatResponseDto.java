package com.example.TrainSeatAllocationSystem.seat.dtos;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SeatResponseDto {
    private Long id;

    private int seatNo;
    private String berthType;
    private boolean available;

}
