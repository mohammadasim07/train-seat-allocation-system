package com.example.TrainSeatAllocationSystem.coach.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CoachResponseDto {
    private Long id;

    private String coachName;
    private int trainNumber;
}
