package com.example.TrainSeatAllocationSystem.bay.entity;

import com.example.TrainSeatAllocationSystem.coach.entity.CoachEntity;
import com.example.TrainSeatAllocationSystem.seat.entity.SeatEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class BayEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private int bayNumber;

    @ManyToOne
    @JoinColumn(name = "coach_id")
    private CoachEntity coach;

    @OneToMany(
            mappedBy = "bay",
            cascade = CascadeType.ALL
    )
    private List<SeatEntity> seatList = new ArrayList<>();

}
