package com.example.TrainSeatAllocationSystem.seat.entity;

import com.example.TrainSeatAllocationSystem.bay.entity.BayEntity;
import com.example.TrainSeatAllocationSystem.coach.entity.CoachEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Entity
@Getter
@Setter
public class SeatEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int seatNo;
    private String berhtType;
    private boolean available;

    @ManyToOne
    @JoinColumn(name = "bay_no")
    private BayEntity bay;

}
