package com.example.TrainSeatAllocationSystem.bay.entity;

import com.example.TrainSeatAllocationSystem.coach.entity.CoachEntity;
import jakarta.persistence.*;

@Entity
public class BayEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private int bayNumber;

    @ManyToOne
    @JoinColumn(name = "coach_id")
    private CoachEntity coach;

}
