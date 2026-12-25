package com.example.TrainSeatAllocationSystem.coach.service;


import com.example.TrainSeatAllocationSystem.coach.entity.CoachEntity;
import com.example.TrainSeatAllocationSystem.coach.repository.CoachRepository;
import com.example.TrainSeatAllocationSystem.train.entity.TrainEntity;
import com.example.TrainSeatAllocationSystem.train.repository.TrainRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class CoachService {

    private CoachRepository coachRepository;
    private EntityManager entityManager;
    private TrainRepository trainRepository;

    @Transactional
    public void createCoach(CoachEntity coachEntity, int train){
        TrainEntity trainEntity = trainRepository.findByTrainNo(train)
                .orElseThrow(
                        ()->new RuntimeException("Train not found")
                );
        coachEntity.setTrain(trainEntity);
        trainEntity.getCoaches().add(coachEntity);
        entityManager.persist(coachEntity);
    }

}
