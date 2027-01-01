package com.example.TrainSeatAllocationSystem.coach.service;


import com.example.TrainSeatAllocationSystem.bay.dtos.BayResponseDto;
import com.example.TrainSeatAllocationSystem.coach.dtos.CoachRequestDto;
import com.example.TrainSeatAllocationSystem.coach.dtos.CoachResponseDto;
import com.example.TrainSeatAllocationSystem.coach.entity.CoachEntity;
import com.example.TrainSeatAllocationSystem.coach.repository.CoachRepository;
import com.example.TrainSeatAllocationSystem.train.entity.TrainEntity;
import com.example.TrainSeatAllocationSystem.train.repository.TrainRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CoachService {

    private CoachRepository coachRepository;
    private EntityManager entityManager;
    private TrainRepository trainRepository;

    @Transactional
    public CoachResponseDto createCoach(CoachRequestDto coach, Long trainId){
        TrainEntity trainEntity = trainRepository.findById(trainId)
                .orElseThrow(
                        ()->new RuntimeException("Train not found")
                );
        CoachEntity coachEntity = coachRequestDto(coach);
        coachEntity.setTrain(trainEntity);
        trainEntity.getCoaches().add(coachEntity);
        coachRepository.save(coachEntity);
        return coachResponseDto(coachEntity, trainEntity);
    }


    public List<BayResponseDto> getBays(Long coachId) {

        CoachEntity coach = coachRepository.findById(coachId)
                .orElseThrow(() ->
                        new RuntimeException("Coach not found")
                );

        return coach.getBayList()
                .stream()
                .map(bay -> new BayResponseDto(
                        bay.getId(),
                        bay.getBayNumber()
                ))
                .toList();
    }

    private CoachResponseDto coachResponseDto (CoachEntity coach, TrainEntity trainEntity){
        CoachResponseDto coachResponseDto  = new CoachResponseDto();
        coachResponseDto.setCoachName(coach.getCoachName());
        coachResponseDto.setId(coach.getId());
        coachResponseDto.setTrainNumber(trainEntity.getTrainNo());
        return coachResponseDto;
    }
    private CoachEntity coachRequestDto(CoachRequestDto coachRequestDto){
        CoachEntity coachEntity = new CoachEntity();
        coachEntity.setCoachName(coachRequestDto.getCoachName());
        return coachEntity;
    }
}
