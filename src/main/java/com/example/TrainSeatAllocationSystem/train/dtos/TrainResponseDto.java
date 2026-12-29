package com.example.TrainSeatAllocationSystem.train.dtos;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TrainResponseDto {
    private Long id;
    private int trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private LocalTime arrivalTime;
    private LocalTime startTime;

}
