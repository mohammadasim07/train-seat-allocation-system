package com.example.TrainSeatAllocationSystem.coach.entity;


import com.example.TrainSeatAllocationSystem.bay.entity.BayEntity;
import com.example.TrainSeatAllocationSystem.train.entity.TrainEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class CoachEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String coachName;

    @ManyToOne
    @JoinColumn(name = "train_id")
    private TrainEntity train;

    @OneToMany(
            mappedBy = "coach",
            cascade = CascadeType.ALL
    )
    private List<BayEntity> bayList = new ArrayList<>();
}
