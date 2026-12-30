package com.example.TrainSeatAllocationSystem.bay.service;


import com.example.TrainSeatAllocationSystem.bay.dtos.BayResponseDto;
import com.example.TrainSeatAllocationSystem.bay.entity.BayEntity;
import com.example.TrainSeatAllocationSystem.bay.repository.BayRepository;
import com.example.TrainSeatAllocationSystem.coach.entity.CoachEntity;
import com.example.TrainSeatAllocationSystem.coach.repository.CoachRepository;
import com.example.TrainSeatAllocationSystem.seat.dtos.SeatResponseDto;
import com.example.TrainSeatAllocationSystem.seat.entity.SeatEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.DecimalMax;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BayService {
    private CoachRepository coachRepository;
    private BayRepository bayRepository;

    @PersistenceContext
    private EntityManager entityManager;


    @Transactional
    public void createBay(BayEntity bayEntity , Long coachId){
        CoachEntity coach = coachRepository.findById(coachId).orElseThrow(
                ()->new RuntimeException("Coach not found")
        );
        bayEntity.setCoach(coach);
        coach.getBayList().add(bayEntity);
        bayRepository.save(bayEntity);
    }

    public List<SeatResponseDto> getSeat(Long bayId){
        BayEntity bay = bayRepository.findById(bayId).orElseThrow(()->new RuntimeException("Bay not found while searching the seats in train"));
        return bay.getSeatList()
                .stream()
                .map(seat -> new SeatResponseDto(
                        seat.getId(),
                        seat.getSeatNo(),
                        seat.getBerthType(),
                        seat.isAvailable()


                ))
                .toList();
    }





}
