package com.example.TrainSeatAllocationSystem.train.entity;

import com.example.TrainSeatAllocationSystem.coach.entity.CoachEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class TrainEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int trainNo;
    private String trainName;
    private String source;
    private String destination;
    private LocalTime arrivalTime;
    private LocalTime departureTime;

    @OneToMany(
            mappedBy = "train",
            cascade = CascadeType.ALL
    )
    private List<CoachEntity> coaches = new ArrayList<>();

}
