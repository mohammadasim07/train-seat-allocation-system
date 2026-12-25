package com.example.TrainSeatAllocationSystem.train.service;


import com.example.TrainSeatAllocationSystem.train.entity.TrainEntity;
import com.example.TrainSeatAllocationSystem.train.repository.TrainRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TrainService {

    private TrainRepository trainRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void createTrain(TrainEntity trainEntity){
        entityManager.persist(trainEntity);
    }
}
