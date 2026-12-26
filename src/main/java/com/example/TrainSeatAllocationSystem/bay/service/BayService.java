package com.example.TrainSeatAllocationSystem.bay.service;


import com.example.TrainSeatAllocationSystem.bay.entity.BayEntity;
import com.example.TrainSeatAllocationSystem.bay.repository.BayRepository;
import com.example.TrainSeatAllocationSystem.coach.entity.CoachEntity;
import com.example.TrainSeatAllocationSystem.coach.repository.CoachRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class BayService {
    private CoachRepository coachRepository;

    @PersistenceContext
    private EntityManager entityManager;


    @Transactional
    public void createBay(BayEntity bayEntity , String coachNo){
        CoachEntity coach = coachRepository.findByCoachName(coachNo).orElseThrow(
                ()->new RuntimeException("Coach not found")
        );
        bayEntity.setCoach(coach);
        coach.getBayList().add(bayEntity);
        entityManager.persist(bayEntity);
    }

}
